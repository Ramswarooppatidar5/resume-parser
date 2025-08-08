package com.example.integratechat_gpt.service;

import com.example.integratechat_gpt.dto.UserDTO;
import com.example.integratechat_gpt.entity.User;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private static final Logger log = LoggerFactory.getLogger(GeminiService.class);
    private GenAI genAI;
    private ResumeParser resumeParser;

    public GeminiService(GenAI genAI,ResumeParser resumeParser) {
        this.genAI = genAI;
        this.resumeParser = resumeParser;
    }
    public String chat(String prompt)  {
        String response = genAI.askGemini(prompt);
//        ObjectMapper mapper = new ObjectMapper();
//        User profile = mapper.readValue(response, User.class);
//        log.info("profile is"+profile);
        UserDTO userDTO = resumeParser.parseResumeText(response);
        log.info("userDTO :"+userDTO);
        return response;
    }

}

