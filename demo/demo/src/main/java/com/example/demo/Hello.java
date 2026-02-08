package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

	@GetMapping("/hello")
	public String hello() {
		return "hello world";
		
	}
	@GetMapping("/")
	public String home() {
		return"Home page";
	}
	@GetMapping("/about")
	public String aboutus() {
		return" Conquer victory";
	}
	
	
}
