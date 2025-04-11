package net.herit.rookieV2.commons.logger.config;

import org.apache.ibatis.plugin.Interceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import net.herit.rookieV2.commons.logger.interceptor.SqlLoggingInterceptor;

import org.springframework.context.annotation.Bean;

@Profile(value = {"prod", "dev", "local"})
@Configuration
public class DBLogConfig {
	
	 @Bean("sqlLoggingInterceptor") 
	 public Interceptor sqlLoggingInterceptor() {
		 return new SqlLoggingInterceptor(); 
	 }
}
