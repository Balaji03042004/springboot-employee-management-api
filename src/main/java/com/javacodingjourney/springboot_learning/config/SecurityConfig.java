package com.javacodingjourney.springboot_learning.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;


// this mark this as the configuration class
@Configuration
public class SecurityConfig {
	
	// register the return object in spring's application context
	@Bean
	// HttpSecurity ---. configure the security rules
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception
	{
		 // Configure authorization
		// authorizedHttpRequest ----> defines authorization rules for every requests.
		http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
		
		
		
		 // httpBasic -----> Enable HTTP Basic Authentication
		.httpBasic(Customizer.withDefaults());
		
		// build secuirty filter chain.
		return http.build();
		
	}

}
