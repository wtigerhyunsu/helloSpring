package net.herit.apidemo;

import feign.Logger;
import org.springframework.cloud.openfeign.FeignClientProperties;
import org.springframework.context.annotation.Bean;

public class FeignClientConfiguration extends FeignClientProperties.FeignClientConfiguration{
    @Bean
    Logger.Level feignLoggerLevel(){
        return Logger.Level.FULL;
    }
}