package net.herit.chat.interfaces.chatMessage.feign;

import lombok.extern.slf4j.Slf4j;
import net.herit.chat.service.ChatRelayService;
import net.herit.common.logging.annotation.Loggable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import reactor.util.retry.Retry;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Slf4j
@Component
@Loggable(operation = "AiApiClient")
public class AiApiClient {

    private final WebClient webClient;
    private final Duration blockingTimeout;
    private final int maxRetries;

    @Autowired
    public AiApiClient(@Qualifier("aiApiWebClient") WebClient webClient,
                      @Value("${app.ai.api.blocking-timeout:600000}") long blockingTimeoutMs,
                      @Value("${app.retry.max-count:3}") int maxRetries) {
        this.webClient = webClient;
        this.blockingTimeout = Duration.ofMillis(blockingTimeoutMs);
        this.maxRetries = maxRetries;
        log.info("AiApiClient initialized with blocking timeout: {}ms, max retries: {}", blockingTimeoutMs, maxRetries);
    }

    @Loggable(operation = "CallAiApi", performanceThreshold = 5000, logExceptions = true)
    public List<String> callAiApi(ChatRelayService.SimpleAiRequest aiRequest) {
        log.info("Calling AI API");

        try {
            // TODO: Implement proper chat history processing when needed
            List<List<String>> historyArray = new ArrayList<>();

            List<Object> request = new ArrayList<>();
            request.add(aiRequest.getMessage());
            request.add(historyArray);
            request.add("고객 지원");
            request.add(null);

            String eventId = webClient.post()
                .uri("/gradio_api/call/predict")
                .bodyValue(Map.of(
                    "data",request
                ))
                .retrieve()
                .bodyToMono(String.class)
                .retryWhen(Retry.backoff(maxRetries, Duration.ofSeconds(2))
                    .filter(this::isRetryableException)
                    .doBeforeRetry(retrySignal -> 
                        log.warn("Retrying AI API call, attempt: {}, error: {}", 
                                retrySignal.totalRetries() + 1, 
                                retrySignal.failure().getMessage()))
                )
                .map(this::extractEventId)
                .block(blockingTimeout);

            String response = webClient.get()
                .uri("/gradio_api/call/predict/{eventId}", eventId)
                .retrieve()
                .bodyToMono(String.class)
                .retryWhen(Retry.backoff(maxRetries, Duration.ofSeconds(2))
                    .filter(this::isRetryableException)
                    .doBeforeRetry(retrySignal -> 
                        log.warn("Retrying AI API response poll for eventId: {}, attempt: {}, error: {}", 
                                eventId,
                                retrySignal.totalRetries() + 1, 
                                retrySignal.failure().getMessage()))
                )
                .block(blockingTimeout);

            log.info("AI API response received successfully");
            return parseSSEResponse(response);

        } catch (WebClientResponseException e) {
            log.error("AI API error response: Status {}, Body: {}", 
                    e.getStatusCode(), e.getResponseBodyAsString());
            throw new RuntimeException("AI API returned an error: " + e.getStatusCode(), e);
        } catch (WebClientRequestException e) {
            log.error("AI API connection error: {}", e.getMessage());
            throw new RuntimeException("AI API connection failed", e);
        } catch (IllegalStateException e) {
            if (e.getMessage() != null && e.getMessage().contains("Timeout on blocking read")) {
                log.error("AI API blocking timeout: {}", e.getMessage());
                throw new RuntimeException("AI API call timed out (blocking read timeout)", e);
            } else {
                log.error("AI API illegal state: {}", e.getMessage());
                throw new RuntimeException("AI API call failed due to illegal state", e);
            }
        } catch (Exception e) {
            log.error("AI API call failed: {}", e.getMessage());
            throw new RuntimeException("AI API call failed", e);
        }
    }

    private String extractEventId(String json) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonNode = mapper.readTree(json);
            return jsonNode.get("event_id").asText();
        } catch (Exception e) {
            log.error("Failed to extract event_id from response: {}", json, e);
            throw new RuntimeException("Failed to parse event_id from response", e);
        }
    }

    private List<String> parseSSEResponse(String sseResponse) {
        try {
            String[] lines = sseResponse.split("\n");
            List<String> data = new ArrayList<>();
            for (String line : lines) {
                if (line.startsWith("data: ")) {
                    String jsonData = line.substring(6); // Remove "data: " prefix
                    if (jsonData.equals("[DONE]") || jsonData.trim().isEmpty()) {
                        continue;
                    }
                    
                    ObjectMapper mapper = new ObjectMapper();
                    JsonNode dataNode = mapper.readTree(jsonData);
                    
                    if (!dataNode.isEmpty() && dataNode.isArray()) {
                        JsonNode firstElement = dataNode.get(0);
                        if (!firstElement.isEmpty() && firstElement.isArray()) {
                            JsonNode innerArray = firstElement.get(0);
                            if (!innerArray.isEmpty() && innerArray.isArray()) {
                                for (JsonNode messageNode : innerArray) {
                                    if (!messageNode.isNull() && !messageNode.asText().trim().isEmpty()) {
                                        data.add(messageNode.asText());
                                    }
                                }
                            }
                        }
                    }
                }
            }

            return data;
        } catch (Exception e) {
            log.error("Failed to parse SSE response: {}", sseResponse, e);
            throw new RuntimeException("Failed to parse SSE response", e);
        }
    }

    private boolean isRetryableException(Throwable throwable) {
        if (throwable instanceof WebClientResponseException) {
            WebClientResponseException wcre = (WebClientResponseException) throwable;
            // Retry on 5xx server errors and some 4xx client errors
            return wcre.getStatusCode().is5xxServerError() || 
                   wcre.getStatusCode().value() == 408 || // Request Timeout
                   wcre.getStatusCode().value() == 429;   // Too Many Requests
        }
        if (throwable instanceof WebClientRequestException) {
            // Retry on connection issues
            return true;
        }
        if (throwable instanceof IllegalStateException && 
            throwable.getMessage() != null && 
            throwable.getMessage().contains("Timeout on blocking read")) {
            return false;
        }
        return false;
    }
}