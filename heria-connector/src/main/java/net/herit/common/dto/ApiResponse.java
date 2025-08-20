package net.herit.common.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    
    @JsonProperty("result")
    private Result result;
    
    @JsonProperty("data")
    private T data;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Result {
        @JsonProperty("status")
        private int status;
        
        @JsonProperty("message")
        private String message;
    }
    
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(new Result(200, "성공"), data);
    }
    
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(new Result(200, message), data);
    }
    
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(new Result(500, message), null);
    }
    
    public static <T> ApiResponse<T> error(int status, String message) {
        return new ApiResponse<>(new Result(status, message), null);
    }
}