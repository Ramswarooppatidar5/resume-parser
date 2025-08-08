package com.example.integratechat_gpt.controller;


import com.example.integratechat_gpt.service.FileTextExtractor;
import com.example.integratechat_gpt.service.ResumeGeminiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/resume")
public class ResumeParserController {

    private static final Logger log = LoggerFactory.getLogger(ResumeParserController.class);
    private final FileTextExtractor extractor;
//    private final ResumeChatGPTService resumeChatGPTService;
    private final ResumeGeminiService resumeGeminiService;

    public ResumeParserController(FileTextExtractor extractor,ResumeGeminiService resumeGeminiService) {
        this.extractor = extractor;
//        this.resumeChatGPTService = resumeChatGPTService;
        this.resumeGeminiService = resumeGeminiService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadResume(@RequestParam("file") MultipartFile file) {
        try {
            String text = extractor.extractText(file);
//            String response = resumeChatGPTService.extractStructuredInfo(text);
            return ResponseEntity.ok("");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }
    @PostMapping("/upload/gemini")
    public ResponseEntity<?> uploadResumeGemini(@RequestParam("file") MultipartFile file) {
        try {
            String text = extractor.extractText(file);
            String response = resumeGeminiService.extractStructuredInfo(text);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }
}

