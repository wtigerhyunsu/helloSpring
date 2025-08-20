package net.herit.chat.interfaces.chatMessage.controller.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class ChatMessage {
    
    @JsonProperty("txid")
    private String txid;
    
    @JsonProperty("message")
    private String message;
    
    @JsonProperty("chatHistory")
    private List<ChatV1Dto.ChatHistoryDto> chatHistory;
    
    @JsonProperty("callbackUrl")
    private String callbackUrl;
    
    @JsonProperty("retryCount")
    private int retryCount;
    
    public ChatMessage(String txid, String message, List<ChatV1Dto.ChatHistoryDto> chatHistory, String callbackUrl, int retryCount) {
        this.txid = txid;
        this.message = message;
        this.chatHistory = chatHistory;
        this.callbackUrl = callbackUrl;
        this.retryCount = retryCount;
    }
    
    public ChatMessage(String txid, ChatV1Dto.Request request) {
        this.txid = txid;
        this.message = request.getMessage();
        this.chatHistory = request.getChatHistory();
        this.callbackUrl = request.getCallbackUrl();
        this.retryCount = 0;
    }
    
    public ChatMessage withIncrementedRetry() {
        return new ChatMessage(txid, message, chatHistory, callbackUrl, retryCount + 1);
    }
    
    public boolean shouldRetry(int maxRetries) {
        return retryCount < maxRetries;
    }
}