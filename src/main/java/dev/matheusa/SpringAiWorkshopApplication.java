package dev.matheusa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAiWorkshopApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringAiWorkshopApplication.class, args);
	}

	/*This is to use multiple ai models
	@Bean
	public ChatClient anthropicChatClient(AnthropicChatModel chatModel) {
		return ChatClient.create(chatModel);
	}

	@Bean
	public ChatClient ollamaChatModel(OllamaChatModel chatModel) {
		return ChatClient.create(chatModel);
	}*/
}
