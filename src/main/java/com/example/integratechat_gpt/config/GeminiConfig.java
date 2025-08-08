package com.example.integratechat_gpt.config;

import com.google.genai.Client;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeminiConfig {

    @Bean
    public Client geminiClient(){
        return new Client();
    }
}
