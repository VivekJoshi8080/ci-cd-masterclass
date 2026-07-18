package com.demo.springbootapp2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WelcomController {
	
	@GetMapping("welcome")
	public ResponseEntity<String> welcome(){
		return ResponseEntity.ok("Welcome to springboot app");
	}
	
	@GetMapping("msg")
	public ResponseEntity<String> msg(){
		return ResponseEntity.ok("Welcome to springboot app message");
	}
	

}
