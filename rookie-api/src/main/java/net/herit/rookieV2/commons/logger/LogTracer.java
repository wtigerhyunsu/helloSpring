package net.herit.rookieV2.commons.logger;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LogTracer {

	String logType() default "SVC";
	String svcClass() default "";
	String apiClass() default "";
	String apiAppType() default "";
}
