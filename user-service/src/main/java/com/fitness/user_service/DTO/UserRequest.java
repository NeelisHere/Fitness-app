package com.fitness.user_service.DTO;

import com.fitness.user_service.model.User;
import com.fitness.user_service.model.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequest {
    @Email(message = "Email must be valid")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @NotBlank(message = "Name is required")
    private String name;

    public static User convert(UserRequest request) {
        return User.builder()
                .email(request.getEmail())
                .password(request.getPassword())
                .role(UserRole.USER)
                .name(request.getName())
                .build();
    }
}