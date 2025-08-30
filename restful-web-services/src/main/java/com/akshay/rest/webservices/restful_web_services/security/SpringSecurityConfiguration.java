
package com.akshay.rest.webservices.restful_web_services.security;

import static org.springframework.security.config.Customizer.withDefaults;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurityConfiguration {

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

//		1.All request to be authenticated
		http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated());

//		2. if a request is not authenticated a web page is shown
		http.httpBasic(withDefaults()); // shows poppu instead of web page

		// 3. disable csrf -> for post and put
		http.csrf().disable();
		return http.build();
	}

}
