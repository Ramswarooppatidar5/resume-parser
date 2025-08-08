package com.example.integratechat_gpt.service;

import org.apache.tika.exception.TikaException;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.sax.BodyContentHandler;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import org.xml.sax.SAXException;

import java.io.IOException;
import java.io.InputStream;

@Component
public class FileTextExtractor {

    public String extractText(MultipartFile file) throws IOException, TikaException, SAXException {
        AutoDetectParser parser = new AutoDetectParser();
        BodyContentHandler handler = new BodyContentHandler(-1); // No text size limit
        Metadata metadata = new Metadata();

        try (InputStream inputStream = file.getInputStream()) {
            parser.parse(inputStream, handler, metadata, new ParseContext());
            return handler.toString();
        }
    }
}

