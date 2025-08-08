package com.example.integratechat_gpt.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ResumeGeminiService {
    private static final Logger log = LoggerFactory.getLogger(ResumeGeminiService.class);
    private GeminiService geminiService;
    public ResumeGeminiService(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    public String extractStructuredInfo(String resumeText) {
        String prompt = """
            Extract structured resume data in JSON format with fields:
            {
              fullName, email, phoneNumber, dob,
              linkedIn, githube,
              skills[], eduaction[], educationDTOS[{degree, stream, collage, year}],
              workExperience[{companyName, role, startDate, endDate, description in sort 50-100 words}],
              yesrOfExperience
            }
            
            Resume Text:
            %s
            """.formatted(resumeText);

        return geminiService.chat(prompt);
    }
}
