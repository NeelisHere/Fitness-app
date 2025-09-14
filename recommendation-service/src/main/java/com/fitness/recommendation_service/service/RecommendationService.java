package com.fitness.recommendation_service.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fitness.recommendation_service.DTO.ActivityEvent;
import com.fitness.recommendation_service.DTO.response.RecommendationResponse;
import com.fitness.recommendation_service.config.RabbitMQConfig;
import com.fitness.recommendation_service.exception.CommonException;
import com.fitness.recommendation_service.model.Recommendation;
import com.fitness.recommendation_service.repository.RecommendationRepository;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;
    private final GeminiService geminiService;

    public List<Recommendation> getUserRecommendations(String userId) {
        return recommendationRepository.findByUserId(userId);
    }

    public Recommendation getActivityRecommendation(String activityId) {
        return recommendationRepository.findByActivityId(activityId)
                .orElseThrow(() ->
                        new CommonException("No recommendations found against the activity", HttpStatus.NOT_FOUND)
                );
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void processActivity(ActivityEvent activityEvent) {
//        System.out.println(activityEvent);
        Recommendation recommendation = generateRecommendation(activityEvent);
        recommendationRepository.save(recommendation);
    }

    public Recommendation generateRecommendation(ActivityEvent activityEvent) {
        String response = geminiService.generateRecommendation(activityEvent)
                .replaceAll("(?s)```json|```", "")
                .trim();
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response);

            String recommendation = root.path("analysis").asText();

            List<String> improvements = new ArrayList<>();
            for (JsonNode node : root.path("improvements")) {
                String area = node.path("area").asText();
                String recom = node.path("recommendation").asText();
                improvements.add(area + " - " + recom);
            }
            List<String> suggestions = new ArrayList<>();
            for (JsonNode node : root.path("suggestions")) {
                String workout = node.path("workout").asText();
                String desc = node.path("description").asText();
                suggestions.add(workout + " - " + desc);
            }
            List<String> safety = new ArrayList<>();
            for (JsonNode node : root.path("safety")) {
                safety.add(node.asText());
            }
            return Recommendation.builder()
                    .activityId(activityEvent.getId())
                    .userId(activityEvent.getUserId())
                    .recommendation(recommendation)
                    .improvements(improvements)
                    .suggestions(suggestions)
                    .safety(safety)
                    .build();
        } catch (Exception e) {
            throw new CommonException("Json Serialization error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
