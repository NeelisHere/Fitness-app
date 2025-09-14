package com.fitness.recommendation_service.controller;

import com.fitness.recommendation_service.DTO.request.RecommendationRequest;
import com.fitness.recommendation_service.DTO.response.RecommendationResponse;
import com.fitness.recommendation_service.model.Recommendation;
import com.fitness.recommendation_service.service.RecommendationService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/recommendations")
public class RecommendationController {
    private final RecommendationService recommendationService;

    @GetMapping(value = "/user/{userId}")
    @Operation(summary = "Get all the recommendations for a particular user")
    public ResponseEntity<List<Recommendation>> getUserRecommendations(
            @PathVariable String userId) {
        return ResponseEntity.ok(recommendationService.getUserRecommendations(userId));
    }

    @GetMapping(value = "/activity/{activityId}")
    @Operation(summary = "Get recommendation for one particular activity")
    public ResponseEntity<?> getActivityRecommendation(
            @PathVariable String activityId) {
        return ResponseEntity.ok(recommendationService.getActivityRecommendation(activityId));
    }

}
