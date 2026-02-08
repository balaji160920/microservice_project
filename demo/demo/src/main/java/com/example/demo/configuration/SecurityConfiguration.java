package com.example.demo.configuration;

//import java.util.ArrayList;
//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsPasswordService;
//import org.springframework.security.core.userdetails.UserDetailsPasswordService;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.NoOpPasswordEncoder;
//import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    @Autowired
	UserDetailsService userDetailsService;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		
		
		//1.CSRF DISABLE
		// SAME SITE STRICT
		//SESSION- STATELESS
		//2.FUNTIONAL INTERFACE AND LAMBDA EXPRESSION
		
		
		//this line is for disable the csrf token
	   http.csrf(customizer->customizer.disable())
	       .authorizeHttpRequests(request-> request.anyRequest().authenticated())
	   //this line is for enable the form in browser
	       .formLogin(Customizer.withDefaults())
	   //this below line is for enable the request using postman
	       .httpBasic(Customizer.withDefaults())
	   
	   //stateless -means this line will give different different session id for request
	       .sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
	   
		
		return http.build();
		
	}
	
	@Bean public AuthenticationProvider authenticationProvider() { DaoAuthenticationProvider provider=new DaoAuthenticationProvider(userDetailsService); 
	provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
	provider.setUserDetailsPasswordService((UserDetailsPasswordService) userDetailsService); 
	return provider; } 

	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder(12);
	}


}
	
	/*
	//userdetails service this is used to verify the username and password 
	//creating multiple username and password
	@Bean
	public UserDetailsService userDetailsService() {
		
		List<UserDetails>  users=new ArrayList<>();
		
		UserDetails user1=User.withDefaultPasswordEncoder()
				.username("Suba")
				.password("2404")
				.roles("USER")
				.build();
		
		UserDetails user2=User.withDefaultPasswordEncoder()
				.username("Dhanu")
				.password("2107")
				.roles("USER")
				.build();
		
		UserDetails user3=User.withDefaultPasswordEncoder()
				.username("Kamachi")
				.password("0101")
				.roles("USER")
				.build();
				
		users.add(user1);
		users.add(user2);
		users.add(user3);
				
				
		return new InMemoryUserDetailsManager(users);
	}
}
*/
