package com.springai.spring_ai_monitoring.service;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import com.springai.spring_ai_monitoring.dto.AiResponse;

@Service
public class AiService {

	private final ChatClient chatClient;

	public AiService(ChatClient chatClient) {
		this.chatClient = chatClient;
	}

	public AiResponse askAi(String query) {
		String  response = chatClient.prompt(query).call().content();
		return new AiResponse(response,true);
	}

}
