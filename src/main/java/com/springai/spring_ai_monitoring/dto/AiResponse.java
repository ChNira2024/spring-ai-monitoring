package com.springai.spring_ai_monitoring.dto;

public class AiResponse {

	String response;
	Boolean status;
	public AiResponse(String response, Boolean status) {
		super();
		this.response = response;
		this.status = status;
	}
	
	
}
