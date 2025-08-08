package com.example.integratechat_gpt.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Service
public class OpenAIService {

    private static final Logger log = LoggerFactory.getLogger(OpenAIService.class);
    @Value("${openai.api.key}")
    String apiKey;

    @Value("${openai.model}")
    String model;

    @Value("${openai.url}")
    String url;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.openai.com")
            .defaultHeader(HttpHeaders.AUTHORIZATION, "Bearer " + apiKey)
            .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
            .build();

    public String chat(String prompt) {
        log.info("inside chat method ++++++++++++"+prompt);
        Map<String, Object> message1 = Map.of(
                "role", "system",
                "content", "You are a helpful assistant who returns only JSON."
        );

        Map<String, Object> message2 = Map.of(
                "role", "user",
                "content", prompt
        );

        Map<String, Object> requestBody = Map.of(
                "model", model,
                "messages", List.of(message1, message2),
                "temperature", 0.7
        );

        JsonNode response = webClient.post()
                .uri("/v1/chat/completions")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(JsonNode.class)
                .block();
        log.info("response is :"+response);

        return response
                .get("choices")
                .get(0)
                .get("message")
                .get("content")
                .asText();
    }
}
