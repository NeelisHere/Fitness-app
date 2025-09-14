package com.fitness.activity_service.DTO;

import com.fitness.activity_service.model.Activity;
import com.fitness.activity_service.model.ActivityType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
public class ActivityRequest {
    @NotBlank(message = "User ID is required")
    private String userId;

    @NotNull(message = "Activity type is required")
    private ActivityType type;

    @NotNull(message = "Duration is required")
    @Positive(message = "Duration must be a positive value (in minutes)")
    private Integer duration;

    @NotNull(message = "Calories burnt is required")
    @PositiveOrZero(message = "Calories burnt cannot be negative")
    private Integer caloriesBurnt;

    private Map<String, Object> additionalMetrics;

    @NotNull(message = "Start time is required")
    private LocalDateTime startTime;

    public static Activity toEntity(ActivityRequest request) {
        return Activity.builder()
                .userId(request.getUserId())
                .type(request.getType())
                .duration(request.getDuration())
                .caloriesBurnt(request.getCaloriesBurnt())
                .additionalMetrics(request.getAdditionalMetrics())
                .startTime(request.getStartTime())
                .build();
    }
}
