package com.epam.rd.autocode.assessment.appliances.config;


import java.text.Normalizer.Form;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public InMemoryUserDetailsManager userDetailsService() {
		UserDetails employee = User.withUsername("employee")
				.password(passwordEncoder().encode("emp1234"))
				.roles("EMPLOYEE")
				.build();
		
		UserDetails client = User.withUsername("client")
				.password(passwordEncoder().encode("cli1234"))
				.roles("CLIENT")
				.build();
		
		return new InMemoryUserDetailsManager(employee, client);
	}
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(auth -> auth
				.requestMatchers("/orders/**").hasAnyRole("EMPLOYEE", "CLIENT")
				.requestMatchers("/appliance/**", "/employees/**", "/manufacturers/**", "/orders/approve/**")
				.hasRole("EMPLOYEE")
				.requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
				.anyRequest().authenticated()
		) 
		.formLogin(form -> form
				.permitAll())
		.logout(logout -> logout
				.permitAll());
		return http.build();
	}
}
