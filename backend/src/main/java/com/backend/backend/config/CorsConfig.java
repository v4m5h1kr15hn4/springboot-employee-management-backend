package com.backend.backend.config;

import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CorsConfig implements WebMvcConfigurer {
	
	
	@Override
	    public void addCorsMappings(CorsRegistry registry) {

	        registry.addMapping("/**")
	                .allowedOriginPatterns("http://*:3000")
	                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
	                .allowedHeaders("*")
	                .allowCredentials(true);
	    }
}
