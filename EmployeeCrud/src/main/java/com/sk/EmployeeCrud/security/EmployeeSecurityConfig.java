package com.sk.EmployeeCrud.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


//used for in memory authentication
//@Configuration
//@EnableWebSecurity
public class EmployeeSecurityConfig {

	@Bean
	public UserDetailsService ususerDetailService() {
		
		UserDetails admin = User.withDefaultPasswordEncoder().username("siva").password("siva12345").roles("ADMIN").build();
		UserDetails user = User.withDefaultPasswordEncoder().username("raj").password("raj12345").roles("USER").build();
		UserDetails manager = User.withDefaultPasswordEncoder().username("kavin").password("kavin12345").roles("MANAGER").build();
		
		
		return new InMemoryUserDetailsManager(user,admin,manager);
		
	}
	
	public SecurityFilterChain securityFilertChain(HttpSecurity http) throws Exception {
		http.csrf().disable().authorizeHttpRequests()
		.requestMatchers(HttpMethod.GET,"/employees").hasRole("USER")
		.requestMatchers(HttpMethod.GET, "/employees").hasRole("ADMIN")
		.requestMatchers(HttpMethod.GET,"/employees").hasRole("MANAGER")
		.requestMatchers(HttpMethod.POST, "/employee").hasRole("ADMIN")
		.requestMatchers(HttpMethod.POST, "/employee").hasRole("MANAGER")
		.requestMatchers(HttpMethod.POST, "/employee").hasRole("USER")
		.requestMatchers(HttpMethod.PUT, "/employee/**").hasRole("USER")
		.anyRequest().authenticated().and().httpBasic();
		
		return http.build();
		
	}
}
