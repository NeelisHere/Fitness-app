package com.fitness.recommendation_service.service;

import com.fitness.recommendation_service.DTO.ActivityEvent;
import com.fitness.recommendation_service.model.Recommendation;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class GeminiService {
    public static final String GEMINI_API_KEY = "AIzaSyBCunh7DPvGNvPI5UvVmDUwtuHLatFKJik";
    private static final String GEMINI_MODEL_NAME = "gemini-2.0-flash";

    public String generatePrompt(ActivityEvent activityEvent) {
        return String.format(
            """
            Analyze the following activity:
            activity type: %s
            duration: %d minutes
            calories burned: %d,
            additional metrics: %s
            start time: %s
            
            Analyze the above activity and provide the response in this exact json response type:
            {
                "analysis": "analysis of the activity",
                "improvements": [
                    "area": "area name",
                    "recommendation: "Detailed recommendation"
                ],
                "suggestions": [
                    "workout": "workout name",
                    "description": "detailed workout description"
                ],
                "safety": [
                    "safety point - 1", ..., "safety point - n"
                ]
            }
            """,
            activityEvent.getType(),
            activityEvent.getDuration(),
            activityEvent.getCaloriesBurnt(),
            activityEvent.getAdditionalMetrics(),
            activityEvent.getStartTime()
        );
    }

    public String generateRecommendation(ActivityEvent activityEvent) {
        try (Client client = Client.builder().apiKey(GeminiService.GEMINI_API_KEY).build()) {
            GenerateContentResponse response = client.models.generateContent(
                    GEMINI_MODEL_NAME,
                    generatePrompt(activityEvent),
                    null
            );
            return response.text();
        }
    }
}
