package net.herit.chat.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import net.herit.chat.service.ChatRelayService;
import net.herit.chat.interfaces.chatMessage.controller.ChatController;
import net.herit.chat.interfaces.chatMessage.controller.dto.ChatV1Dto;
import net.herit.common.logging.LoggingContextManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Arrays;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(ChatController.class)
class ChatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ChatRelayService chatRelayService;
    
    @MockBean
    private LoggingContextManager loggingContextManager;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void should_return_200_when_request_is_valid() throws Exception {
        String txid = "123e4567-e89b-12d3-a456-426614174000";
        ChatV1Dto.ChatHistoryDto history = new ChatV1Dto.ChatHistoryDto("user", "Hi");
        ChatV1Dto.Request request = new ChatV1Dto.Request(
            "Hello", 
            Arrays.asList(history), 
            "https://example.com/callback"
        );
        
        when(chatRelayService.processChatRequest(any(String.class), any(ChatV1Dto.Request.class)))
            .thenReturn(Arrays.asList("title,AI Response", "This is the AI response"));
        
        mockMvc.perform(post("/api/v1/chat")
                .header("X-TX-ID", txid)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result.status").value(200))
                .andExpect(jsonPath("$.data[0].title").value("AI Response"))
                .andExpect(jsonPath("$.data[0].answer").value("This is the AI response"));
    }

    @Test
    void should_return_400_when_txid_header_is_missing() throws Exception {
        ChatV1Dto.ChatHistoryDto history = new ChatV1Dto.ChatHistoryDto("user", "Hi");
        ChatV1Dto.Request request = new ChatV1Dto.Request(
            "Hello", 
            Arrays.asList(history), 
            "https://example.com/callback"
        );
        
        mockMvc.perform(post("/api/v1/chat")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void should_return_400_when_message_is_blank() throws Exception {
        String txid = "123e4567-e89b-12d3-a456-426614174000";
        ChatV1Dto.Request request = new ChatV1Dto.Request(
            "", 
            Arrays.asList(), 
            "https://example.com/callback"
        );
        
        mockMvc.perform(post("/api/v1/chat")
                .header("X-TX-ID", txid)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void should_return_200_when_callback_url_is_blank() throws Exception {
        String txid = "123e4567-e89b-12d3-a456-426614174000";
        ChatV1Dto.Request request = new ChatV1Dto.Request(
            "Hello", 
            Arrays.asList(), 
            ""
        );
        
        when(chatRelayService.processChatRequest(any(String.class), any(ChatV1Dto.Request.class)))
            .thenReturn(Arrays.asList("title,AI Response", "This is the AI response"));
        
        mockMvc.perform(post("/api/v1/chat")
                .header("X-TX-ID", txid)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result.status").value(200));
    }

    @Test
    void should_return_400_when_txid_is_invalid() throws Exception {
        String txid = "invalid-uuid";
        ChatV1Dto.ChatHistoryDto history = new ChatV1Dto.ChatHistoryDto("user", "Hi");
        ChatV1Dto.Request request = new ChatV1Dto.Request(
            "Hello", 
            Arrays.asList(history), 
            "https://example.com/callback"
        );
        
        when(chatRelayService.processChatRequest(any(String.class), any(ChatV1Dto.Request.class)))
            .thenThrow(new RuntimeException("X-TX-ID must be a valid UUID"));
        
        mockMvc.perform(post("/api/v1/chat")
                .header("X-TX-ID", txid)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.error").value("Internal server error"));
    }
}