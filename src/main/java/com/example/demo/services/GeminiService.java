package com.example.demo.services;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final Client client = new Client();

    public String generateDescription(String title) {
        String prompt = "Write a short, engaging 2-3 sentence description for the movie titled \"" + title + "\".";
        GenerateContentResponse response = client.models.generateContent("gemini-3.5-flash", prompt, null);
        return response.text();
    }
}
