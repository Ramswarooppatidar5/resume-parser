package com.example.integratechat_gpt.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GenAI {

    @Autowired
    private Client client;


    public String askGemini(String promots){
//        GenerateContentResponse response =
//                client.models.generateContent(
//                        "gemini-2.5-flash",
//                        "Explain how AI works in a few words",
//                        null);
        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        promots,
                        null);

        System.out.println(response.text());
        return response.text();
    }
}
