package com.fitness.activity_service.controller;

import com.fitness.activity_service.DTO.ActivityRequest;
import com.fitness.activity_service.DTO.ActivityResponse;
import com.fitness.activity_service.service.ActivityService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/activities")
public class ActivityController {
    private final ActivityService activityService;

    @PostMapping
    @Operation(summary = "Create a new activity")
    public ResponseEntity<ActivityResponse> addActivity(@RequestBody @Valid ActivityRequest activityRequest) {
        ActivityResponse activityResponse = activityService.addActivity(activityRequest);
        return new ResponseEntity<>(activityResponse, HttpStatus.CREATED);
    }
}
