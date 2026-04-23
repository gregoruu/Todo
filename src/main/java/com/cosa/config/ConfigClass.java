package com.cosa.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class ConfigClass {
	@Bean
	public SecurityFilterChain security(HttpSecurity http) {
		http.authorizeHttpRequests((authorize) -> authorize
				.requestMatchers("/api/test","/h2-console/**","/api/swagger/**","/swagger-ui/**","/swagger-ui.html/**","/v3/api-docs/**").permitAll()
			.anyRequest().authenticated()
		)
		.csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**")
                .disable()
            )
		.headers(head -> head.frameOptions(frame -> frame.sameOrigin()));
		http.httpBasic(Customizer.withDefaults());
		http.sessionManagement(t -> t.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		return http.build();
	}
}
