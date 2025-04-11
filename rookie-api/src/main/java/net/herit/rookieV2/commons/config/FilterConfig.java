package net.herit.rookieV2.commons.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import net.herit.rookieV2.commons.filter.HttpWrapperFilter;

@Configuration
public class FilterConfig implements WebMvcConfigurer {

	@Bean
	public FilterRegistrationBean<OncePerRequestFilter> getFilterRegistrationBean() {
		return new FilterRegistrationBean<>(new HttpWrapperFilter());
	}
}
