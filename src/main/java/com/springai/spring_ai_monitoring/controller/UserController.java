package com.springai.spring_ai_monitoring.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springai.spring_ai_monitoring.controller.dto.UserDto;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
	
	@GetMapping
	public ResponseEntity<UserDto> getUser() {
		
		UserDto user = new UserDto("Niranjan",101,"Hyd");
		return ResponseEntity.ok(user);
	}

}
