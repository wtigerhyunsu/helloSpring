package net.herit.apidemo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class Exception{
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> validationException(MethodArgumentNotValidException ex){
        Map<String, Map<String, String>> responseResultTemplate = new HashMap<>();
        Map<String, String> responseStatsTemplate = new HashMap<>();
        StringBuilder sb = new StringBuilder();

        for(ObjectError error :ex.getBindingResult().getAllErrors()){
            sb.append(error.getDefaultMessage());
        }
        responseStatsTemplate.put("code", String.valueOf(HttpStatus.BAD_REQUEST.value()));
        responseStatsTemplate.put("message", sb.toString());

        responseResultTemplate.put("result", responseStatsTemplate);

        return ResponseEntity.badRequest().body(formatJson(responseResultTemplate));
    }

    private String formatJson(Map<String, Map<String, String>> responseResultTemplate) {
        ObjectMapper mapper = new ObjectMapper();
        String jsonResponse = "";
        try {
            return jsonResponse = mapper.writeValueAsString(responseResultTemplate);
        } catch (JsonProcessingException e) {
            return jsonResponse = "{\"error\": \"Failed to process error response\"}";
        }
    }
}
