package com.fitness.activity_service.service;

import com.fitness.activity_service.DTO.ActivityRequest;
import com.fitness.activity_service.DTO.ActivityResponse;
import com.fitness.activity_service.Repository.ActivityRepository;
import com.fitness.activity_service.client.UserClient;
import com.fitness.activity_service.config.RabbitMQConfig;
import com.fitness.activity_service.exception.CommonException;
import com.fitness.activity_service.exception.GlobalExceptionHandler;
import com.fitness.activity_service.model.Activity;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository activityRepository;
    private final UserClient userClient;
    private final RabbitTemplate rabbitTemplate;

    public ActivityResponse addActivity(ActivityRequest activityRequest) {
        boolean isUserValid = userClient.verifyUser(activityRequest.getUserId());
        if (!isUserValid) {
            throw new CommonException("User not valid!", HttpStatus.NOT_FOUND);
        }
        Activity activity = activityRepository.save(ActivityRequest.toEntity(activityRequest));
        rabbitTemplate.convertAndSend(RabbitMQConfig.EXCHANGE, RabbitMQConfig.ROUTING_KEY, activity);
        return ActivityResponse.fromEntity(activity);
    }
}
