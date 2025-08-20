package net.herit.chat.interfaces.chatMessage.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.herit.chat.service.ChatRelayService;
import net.herit.chat.interfaces.chatMessage.controller.dto.ChatV1Dto;
import net.herit.common.dto.ApiResponse;
import net.herit.common.logging.LoggingContextManager;
import net.herit.common.logging.annotation.Loggable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Slf4j
@CrossOrigin(originPatterns = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
@RestController
@RequestMapping("/api/v1/chat")
@RequiredArgsConstructor
@Loggable(operation = "ChatController")
public class ChatController {

    private final ChatRelayService chatRelayService;
    private final LoggingContextManager loggingContextManager;

    @PostMapping
    @Loggable(operation = "ProcessChatRequest", logParameters = true, performanceThreshold = 3000)
    public ResponseEntity<ApiResponse<List<ChatV1Dto.ChatResponseDto>>> chat(
            @RequestHeader("X-TX-ID") String txid,
            @Valid @RequestBody ChatV1Dto.Request request) {
        
        // Set TXID in MDC for this request
        loggingContextManager.setTxid(txid);
        
        try {
            log.info("Processing chat request - message length: {}", 
                    request.getMessage() != null ? request.getMessage().length() : 0);
            
            List<String> result = chatRelayService.processChatRequest(txid, request);
            
            // Handle empty response from AI API
            if (result == null || result.isEmpty()) {
                log.warn("AI API returned empty response");
                ChatV1Dto.ChatResponseDto chatResponse = new ChatV1Dto.ChatResponseDto(
                    "AI API returned empty response",
                    "Please try again later"
                );
                List<ChatV1Dto.ChatResponseDto> responseList = List.of(chatResponse);
                ApiResponse<List<ChatV1Dto.ChatResponseDto>> response = ApiResponse.success(responseList);
                return ResponseEntity.ok(response);
            }
            
            // Handle insufficient response data
            if (result.size() < 2) {
                log.warn("AI API returned insufficient data - expected 2 items, got {}", result.size());
                ChatV1Dto.ChatResponseDto chatResponse = new ChatV1Dto.ChatResponseDto(
                    "Insufficient response data",
                    result.size() > 0 ? result.get(0) : "No response available"
                );
                List<ChatV1Dto.ChatResponseDto> responseList = List.of(chatResponse);
                ApiResponse<List<ChatV1Dto.ChatResponseDto>> response = ApiResponse.success(responseList);
                return ResponseEntity.ok(response);
            }
            
            // Parse response safely
            String firstItem = result.get(0);
            String[] parts = firstItem.split(",", 2); // Limit split to avoid issues
            String title = parts.length > 1 ? parts[1] : firstItem;
            String responseText = result.get(1);
            
            ChatV1Dto.ChatResponseDto chatResponse = new ChatV1Dto.ChatResponseDto(title, responseText);
            
            List<ChatV1Dto.ChatResponseDto> responseList = List.of(chatResponse);
            ApiResponse<List<ChatV1Dto.ChatResponseDto>> response = ApiResponse.success(responseList);
            
            log.info("Chat request completed successfully");
            return ResponseEntity.ok(response);
            
        } finally {
            // Clear MDC context when request is done
            loggingContextManager.clearContext();
        }
    }
}