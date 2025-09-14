package com.fitness.user_service.controller;

import com.fitness.user_service.DTO.UserRequest;
import com.fitness.user_service.DTO.UserResponse;
import com.fitness.user_service.model.User;
import com.fitness.user_service.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping(value = "/register", consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Create a new user", description = "Register a new user in the system")
    public ResponseEntity<UserResponse> register(@RequestBody @Valid UserRequest userRequest) {
        UserResponse user = userService.register(userRequest);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping(value = "/profile/{userId}")
    @Operation(summary = "Get a user by ID", description = "Fetch a user using their unique ID")
    public ResponseEntity<UserResponse> getProfile(@PathVariable String userId) {
        UserResponse user = userService.getProfile(userId);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @GetMapping(value = "/verify/{userId}")
    @Operation(summary = "Verify userId", description = "Verify userId")
    public ResponseEntity<Boolean> verifyUser(@PathVariable String userId) {
        Boolean isUserValid = userService.verifyUser(userId);
        return new ResponseEntity<>(isUserValid, HttpStatus.OK);
    }
}
