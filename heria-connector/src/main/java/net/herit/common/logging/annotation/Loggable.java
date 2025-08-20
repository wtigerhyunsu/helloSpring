package net.herit.common.logging.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Loggable {
    
    String operation() default "";
    boolean logEntry() default true;
    boolean logExit() default true;
    boolean logExecutionTime() default true;
    boolean logParameters() default false;
    boolean logReturnValue() default false;
    boolean logExceptions() default true;
    long performanceThreshold() default 1000;
    LogLevel level() default LogLevel.INFO;
    
    enum LogLevel {
        TRACE, DEBUG, INFO, WARN, ERROR
    }
}