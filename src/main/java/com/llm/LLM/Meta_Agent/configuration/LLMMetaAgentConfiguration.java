package com.llm.LLM.Meta_Agent.Configuration;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.model.openai.autoconfigure.OpenAiConnectionProperties;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LLMMetaAgentConfiguration {

	@Value("${model1.id}")
	private String Model1;
	
	@Value("${model2.id}")
	private String Model2;
	
	@Value("${metamodel.id}")
	private String MetaModel;
	
	private final String API_KEY;
	private final String BASE_URL;
	
	public LLMMetaAgentConfiguration(OpenAiConnectionProperties con) {
		this.API_KEY=con.getApiKey();
		this.BASE_URL=con.getBaseUrl();System.out.println(BASE_URL+"     "+API_KEY);
	}
	
	@Bean
	@Qualifier("model1")
	public OpenAiChatModel model1() {
		
		//Making option for custom model and openaiapi they will make an openaichatmodel which is load into chatclient
		var options=OpenAiChatOptions.builder().model(Model1).build();
		var openaiapi=OpenAiApi.builder().apiKey(API_KEY).baseUrl(BASE_URL).build();
		
		return OpenAiChatModel
				.builder()
				.openAiApi(openaiapi)
				.defaultOptions(options)
				.build();

	}
	
	@Bean
	@Qualifier("model2")
	public OpenAiChatModel model2() {
		
		var options=OpenAiChatOptions.builder().model(Model2).build();
		var openaiapi=OpenAiApi.builder().apiKey(API_KEY).baseUrl(BASE_URL).build();
		
		return OpenAiChatModel
				.builder()
				.openAiApi(openaiapi)
				.defaultOptions(options)
				.build();

	}
	
	@Bean
	@Qualifier("metamodel")
	public OpenAiChatModel nvidiamodel() {
		
		var options=OpenAiChatOptions.builder().model(MetaModel).build();
		var openaiapi=OpenAiApi.builder().apiKey(API_KEY).baseUrl(BASE_URL).build();
		
		return OpenAiChatModel
				.builder()
				.openAiApi(openaiapi)
				.defaultOptions(options)
				.build();

	}
	
	
	@Bean
	public ChatMemory chatMemory() {
		return MessageWindowChatMemory
				.builder()
				.maxMessages(10)
				.build();
	}
}
