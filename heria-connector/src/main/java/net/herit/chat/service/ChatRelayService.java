package net.herit.chat.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.herit.chat.interfaces.chatMessage.controller.dto.ChatV1Dto;
import net.herit.chat.interfaces.chatMessage.feign.AiApiClient;
import net.herit.common.logging.annotation.Loggable;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Loggable(operation = "ChatRelayService")
public class ChatRelayService {

    private final AiApiClient aiApiClient;

    @Loggable(operation = "ProcessChatRequest", performanceThreshold = 3000, logParameters = true)
    public List<String> processChatRequest(String txid, ChatV1Dto.Request request) {
        log.info("Processing chat request - message length: {}, callback URL provided: {}", 
                request.getMessage() != null ? request.getMessage().length() : 0,
                request.getCallbackUrl() != null);
        
        if (log.isDebugEnabled()) {
            log.debug("Full request details - message: '{}', chatHistory size: {}, callbackUrl: '{}'", 
                     request.getMessage(),
                     request.getChatHistory() != null ? request.getChatHistory().size() : 0,
                     request.getCallbackUrl());
        }

        try {
            // Create a simple request model for the AI API call
            SimpleAiRequest aiRequest = new SimpleAiRequest(txid, request.getMessage());
            
            // Call external AI API
            log.info("Calling external AI API");
            List<String> response = aiApiClient.callAiApi(aiRequest);
            
            log.info("AI API call completed successfully - response size: {} items", 
                    response != null ? response.size() : 0);
            
            if (log.isDebugEnabled() && response != null) {
                log.debug("Full AI API response: {}", response);
            }
            
            return response;
            
        } catch (Exception e) {
            log.error("AI API call failed: {} - {}", e.getClass().getSimpleName(), e.getMessage());
            
            // Re-throw with context (TXID will be automatically included via MDC)
            throw new RuntimeException("Chat relay failed", e);
        }
    }

    /**
     * Simple request model to bridge between controller DTOs and AI API requirements
     */
    public static class SimpleAiRequest {
        private final String txid;
        private final String message;

        public SimpleAiRequest(String txid, String message) {
            this.txid = txid;
            this.message = message;
        }

        public String getTxid() {
            return txid;
        }

        public String getMessage() {
            return message;
        }
    }
}