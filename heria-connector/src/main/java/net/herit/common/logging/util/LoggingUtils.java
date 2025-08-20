package net.herit.common.logging.util;

import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class LoggingUtils {
    
    private static final int MAX_STRING_LENGTH = 1000;
    private static final Set<String> SENSITIVE_FIELDS = Set.of(
        "password", "passwd", "pwd", "secret", "token", "key", "authorization", 
        "auth", "credential", "card", "ssn", "social", "phone", "email", "address"
    );
    
    public static String sanitizeForLogging(Object obj) {
        if (obj == null) {
            return "null";
        }
        
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() > MAX_STRING_LENGTH) {
                return str.substring(0, MAX_STRING_LENGTH) + "... (truncated)";
            }
            return str;
        }
        
        if (obj instanceof Collection) {
            Collection<?> collection = (Collection<?>) obj;
            return String.format("[Collection size=%d]", collection.size());
        }
        
        if (obj instanceof Map) {
            Map<?, ?> map = (Map<?, ?>) obj;
            return String.format("[Map size=%d]", map.size());
        }
        
        if (obj.getClass().isArray()) {
            Object[] array = (Object[]) obj;
            return String.format("[Array length=%d]", array.length);
        }
        
        String str = obj.toString();
        if (str.length() > MAX_STRING_LENGTH) {
            return str.substring(0, MAX_STRING_LENGTH) + "... (truncated)";
        }
        return str;
    }
    
    public static String sanitizeParameters(Object[] args, String[] paramNames) {
        if (args == null || args.length == 0) {
            return "[]";
        }
        
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < args.length; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            
            String paramName = (paramNames != null && i < paramNames.length) ? paramNames[i] : "arg" + i;
            Object value = args[i];
            
            if (isSensitiveField(paramName)) {
                sb.append(paramName).append("=***MASKED***");
            } else {
                sb.append(paramName).append("=").append(sanitizeForLogging(value));
            }
        }
        sb.append("]");
        return sb.toString();
    }
    
    public static String formatExecutionTime(long executionTimeMs) {
        if (executionTimeMs < 1000) {
            return executionTimeMs + "ms";
        } else if (executionTimeMs < 60000) {
            return String.format("%.2fs", executionTimeMs / 1000.0);
        } else {
            long minutes = executionTimeMs / 60000;
            long seconds = (executionTimeMs % 60000) / 1000;
            return String.format("%dm %ds", minutes, seconds);
        }
    }
    
    public static String extractMethodSignature(String methodName, Object[] args) {
        if (args == null || args.length == 0) {
            return methodName + "()";
        }
        
        String paramTypes = Arrays.stream(args)
            .map(arg -> arg == null ? "null" : arg.getClass().getSimpleName())
            .collect(Collectors.joining(", "));
            
        return methodName + "(" + paramTypes + ")";
    }
    
    public static boolean isSensitiveField(String fieldName) {
        if (!StringUtils.hasText(fieldName)) {
            return false;
        }
        
        String lowerFieldName = fieldName.toLowerCase();
        return SENSITIVE_FIELDS.stream().anyMatch(lowerFieldName::contains);
    }
    
    public static String maskSensitiveData(String data) {
        if (data == null || data.length() <= 4) {
            return "****";
        }
        return data.substring(0, 2) + "****" + data.substring(data.length() - 2);
    }
    
    public static String generateOperationName(String className, String methodName) {
        String simpleClassName = className.substring(className.lastIndexOf('.') + 1);
        return simpleClassName + "." + methodName;
    }
}