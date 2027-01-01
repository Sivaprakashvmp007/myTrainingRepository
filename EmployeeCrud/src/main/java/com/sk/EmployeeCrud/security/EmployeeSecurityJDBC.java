package com.sk.EmployeeCrud.security;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;


//used for JDBC authentication  
@Configuration
@EnableWebSecurity
public class EmployeeSecurityJDBC {

	@Bean
	public UserDetailsManager ususerDetailManager(DataSource datasource) {
				
		//return new JdbcUserDetailsManager(datasource);
		
		
		JdbcUserDetailsManager jdbcUserDetManager = new JdbcUserDetailsManager(datasource);
		
		jdbcUserDetManager.setUsersByUsernameQuery(
				"SELECT username, password, enabled from members where username=?");
		
		jdbcUserDetManager.setAuthoritiesByUsernameQuery(
				"SELECT username, authority from roles where username=?");
		
		return new JdbcUserDetailsManager(datasource);
		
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
