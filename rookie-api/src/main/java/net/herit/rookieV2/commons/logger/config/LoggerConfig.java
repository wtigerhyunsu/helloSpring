package net.herit.rookieV2.commons.logger.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.annotation.RequestScope;

import net.herit.rookieV2.commons.logger.dto.CallObject;
import net.herit.rookieV2.commons.logger.dto.OmsObject;

@Configuration
public class LoggerConfig {

	@Bean
	@RequestScope
    public CallObject defaultCallLog() {
        return new CallObject();
    }
	
    @Bean
    @RequestScope
    public OmsObject defaultOmsLog() {
    	return new OmsObject();
    }
}
