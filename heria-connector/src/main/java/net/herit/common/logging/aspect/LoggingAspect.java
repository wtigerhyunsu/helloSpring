package net.herit.common.logging.aspect;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.herit.common.logging.LoggingContextManager;
import net.herit.common.logging.annotation.Loggable;
import net.herit.common.logging.util.LoggingUtils;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {
    
    private final LoggingContextManager loggingContextManager;
    
    @Around("@annotation(net.herit.common.logging.annotation.Loggable) || @within(net.herit.common.logging.annotation.Loggable)")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        
        // Get @Loggable annotation from method or class
        Loggable loggable = AnnotationUtils.findAnnotation(method, Loggable.class);
        if (loggable == null) {
            loggable = AnnotationUtils.findAnnotation(method.getDeclaringClass(), Loggable.class);
        }
        
        if (loggable == null) {
            return joinPoint.proceed();
        }
        
        Logger logger = LoggerFactory.getLogger(method.getDeclaringClass());
        String methodName = method.getName();
        String className = method.getDeclaringClass().getName();
        
        // Determine operation name
        String operationName = StringUtils.hasText(loggable.operation()) 
            ? loggable.operation() 
            : LoggingUtils.generateOperationName(className, methodName);
        
        // Set operation in MDC
        String originalOperation = loggingContextManager.getTxid() != null 
            ? org.slf4j.MDC.get(LoggingContextManager.OPERATION_KEY) 
            : null;
        
        try {
            loggingContextManager.setOperation(operationName);
            
            long startTime = System.currentTimeMillis();
            
            // Log method entry
            if (loggable.logEntry()) {
                logMethodEntry(logger, loggable.level(), methodName, joinPoint.getArgs(), 
                              method.getParameters(), loggable.logParameters());
            }
            
            Object result;
            try {
                result = joinPoint.proceed();
                
                long executionTime = System.currentTimeMillis() - startTime;
                
                // Log method exit
                if (loggable.logExit()) {
                    logMethodExit(logger, loggable.level(), methodName, executionTime, 
                                 result, loggable.logReturnValue(), loggable.logExecutionTime());
                }
                
                // Log performance warning if threshold exceeded
                if (loggable.logExecutionTime() && executionTime > loggable.performanceThreshold()) {
                    logger.warn("Performance threshold exceeded for {}: {}ms (threshold: {}ms)", 
                               operationName, executionTime, loggable.performanceThreshold());
                }
                
                return result;
                
            } catch (Exception e) {
                long executionTime = System.currentTimeMillis() - startTime;
                
                // Log exception
                if (loggable.logExceptions()) {
                    logMethodException(logger, methodName, executionTime, e);
                }
                
                throw e;
            }
            
        } finally {
            // Restore original operation in MDC
            if (originalOperation != null) {
                loggingContextManager.setOperation(originalOperation);
            } else {
                org.slf4j.MDC.remove(LoggingContextManager.OPERATION_KEY);
            }
        }
    }
    
    private void logMethodEntry(Logger logger, Loggable.LogLevel level, String methodName, 
                               Object[] args, Parameter[] parameters, boolean logParameters) {
        String message = "Started " + methodName;
        
        if (logParameters && args != null && args.length > 0) {
            String[] paramNames = new String[parameters.length];
            for (int i = 0; i < parameters.length; i++) {
                paramNames[i] = parameters[i].getName();
            }
            String paramString = LoggingUtils.sanitizeParameters(args, paramNames);
            message += " with parameters: " + paramString;
        }
        
        logAtLevel(logger, level, message);
    }
    
    private void logMethodExit(Logger logger, Loggable.LogLevel level, String methodName, 
                              long executionTime, Object result, boolean logReturnValue, 
                              boolean logExecutionTime) {
        StringBuilder message = new StringBuilder("Completed ").append(methodName);
        
        if (logExecutionTime) {
            message.append(" in ").append(LoggingUtils.formatExecutionTime(executionTime));
        }
        
        if (logReturnValue && result != null) {
            message.append(" with result: ").append(LoggingUtils.sanitizeForLogging(result));
        }
        
        logAtLevel(logger, level, message.toString());
    }
    
    private void logMethodException(Logger logger, String methodName, long executionTime, Exception e) {
        logger.error("Exception in {} after {}: {} - {}", 
                    methodName, 
                    LoggingUtils.formatExecutionTime(executionTime),
                    e.getClass().getSimpleName(), 
                    e.getMessage(), 
                    e);
    }
    
    private void logAtLevel(Logger logger, Loggable.LogLevel level, String message) {
        switch (level) {
            case TRACE:
                if (logger.isTraceEnabled()) {
                    logger.trace(message);
                }
                break;
            case DEBUG:
                if (logger.isDebugEnabled()) {
                    logger.debug(message);
                }
                break;
            case INFO:
                logger.info(message);
                break;
            case WARN:
                logger.warn(message);
                break;
            case ERROR:
                logger.error(message);
                break;
            default:
                logger.info(message);
                break;
        }
    }
}