package net.herit.common.logging;

import org.slf4j.MDC;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.function.Supplier;

@Slf4j
@Component
public class LoggingContextManager {
    
    public static final String TXID_KEY = "txid";
    public static final String REQUEST_ID_KEY = "requestId";
    public static final String USER_ID_KEY = "userId";
    public static final String OPERATION_KEY = "operation";
    
    public void setTxid(String txid) {
        MDC.put(TXID_KEY, txid);
    }
    
    public void setRequestId(String requestId) {
        MDC.put(REQUEST_ID_KEY, requestId);
    }
    
    public void setUserId(String userId) {
        if (userId != null) {
            MDC.put(USER_ID_KEY, maskSensitiveData(userId));
        }
    }
    
    public void setOperation(String operation) {
        MDC.put(OPERATION_KEY, operation);
    }
    
    public String getTxid() {
        return MDC.get(TXID_KEY);
    }
    
    public String generateTxid() {
        String txid = "TX_" + UUID.randomUUID().toString().replace("-", "").substring(0, 12);
        setTxid(txid);
        return txid;
    }
    
    public <T> T executeWithContext(String operation, Supplier<T> execution) {
        String originalOperation = MDC.get(OPERATION_KEY);
        try {
            setOperation(operation);
            return execution.get();
        } finally {
            if (originalOperation != null) {
                setOperation(originalOperation);
            } else {
                MDC.remove(OPERATION_KEY);
            }
        }
    }
    
    public void executeWithContext(String operation, Runnable execution) {
        executeWithContext(operation, () -> {
            execution.run();
            return null;
        });
    }
    
    public void clearContext() {
        MDC.clear();
    }
    
    public void clearTxid() {
        MDC.remove(TXID_KEY);
    }
    
    private String maskSensitiveData(String data) {
        if (data == null || data.length() <= 4) {
            return "****";
        }
        return data.substring(0, 2) + "****" + data.substring(data.length() - 2);
    }
}