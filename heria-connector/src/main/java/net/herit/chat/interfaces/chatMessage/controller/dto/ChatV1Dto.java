package net.herit.chat.interfaces.chatMessage.controller.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;
import java.util.stream.Collectors;

public class ChatV1Dto {
    
    public static class Request {
        @NotBlank(message = "Message is required")
        @JsonProperty("message")
        private String message;
        
        @JsonProperty("chatHistory")
        private List<ChatHistoryDto> chatHistory;
        
        @JsonProperty("callbackUrl")
        private String callbackUrl;
        
        public Request() {}
        
        public Request(String message, List<ChatHistoryDto> chatHistory, String callbackUrl) {
            this.message = message;
            this.chatHistory = chatHistory;
            this.callbackUrl = callbackUrl;
        }
        
        
        public String getMessage() { return message; }
        public List<ChatHistoryDto> getChatHistory() { return chatHistory; }
        public String getCallbackUrl() { return callbackUrl; }
        public void setMessage(String message) { this.message = message; }
        public void setChatHistory(List<ChatHistoryDto> chatHistory) { this.chatHistory = chatHistory; }
        public void setCallbackUrl(String callbackUrl) { this.callbackUrl = callbackUrl; }
    }
    
    public static class ChatHistoryDto {
        @JsonProperty("role")
        private String role;
        
        @JsonProperty("content") 
        private String content;
        
        public ChatHistoryDto() {}
        
        public ChatHistoryDto(String role, String content) {
            this.role = role;
            this.content = content;
        }
        
        public String getRole() { return role; }
        public String getContent() { return content; }
        public void setRole(String role) { this.role = role; }
        public void setContent(String content) { this.content = content; }
    }
    
    public static class Response {
        @JsonProperty("txid")
        private String txid;
        
        @JsonProperty("response")
        private String response;
        
        @JsonProperty("status")
        private String status;
        
        @JsonProperty("timestamp")
        private long timestamp;
        
        public Response() {}
        
        public Response(String txid, String response, String status, long timestamp) {
            this.txid = txid;
            this.response = response;
            this.status = status;
            this.timestamp = timestamp;
        }
        
        public static Response success(String txid, String response) {
            return new Response(txid, response, "success", System.currentTimeMillis());
        }

        public static Response error(String txid, String errorMessage) {
            return new Response(txid, errorMessage, "error", System.currentTimeMillis());
        }
        
        public String getTxid() { return txid; }
        public String getResponse() { return response; }
        public String getStatus() { return status; }
        public long getTimestamp() { return timestamp; }
        public void setTxid(String txid) { this.txid = txid; }
        public void setResponse(String response) { this.response = response; }
        public void setStatus(String status) { this.status = status; }
        public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    }
    
    public static class ChatResponseDto {
        @JsonProperty("title")
        private String title;
        
        @JsonProperty("answer")
        private String answer;
        
        public ChatResponseDto() {}
        
        public ChatResponseDto(String title, String answer) {
            this.title = title;
            this.answer = answer;
        }
        
        public String getTitle() { return title; }
        public String getAnswer() { return answer; }
        public void setTitle(String title) { this.title = title; }
        public void setAnswer(String answer) { this.answer = answer; }
    }
}