package com.springai.spring_ai_monitoring.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springai.spring_ai_monitoring.dto.AiResponse;
import com.springai.spring_ai_monitoring.service.AiService;

@RestController
//@RequestMapping("/api/v1/ai")
public class AiController {
	
	private final AiService aiService;
	
	public AiController(AiService aiService) {
		this.aiService = aiService;
	}

	@PostMapping
	public ResponseEntity<AiResponse> askFromAI(@RequestParam("query") String query){
		AiResponse aiResponse =  aiService.askAi(query);
		return ResponseEntity.ok(aiResponse);
	}

}
