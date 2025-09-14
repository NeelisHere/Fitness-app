package com.fitness.user_service.service;

import com.fitness.user_service.DTO.UserRequest;
import com.fitness.user_service.DTO.UserResponse;
import com.fitness.user_service.exception.CommonException;
import com.fitness.user_service.model.User;
import com.fitness.user_service.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public UserResponse register(UserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new CommonException("User already exists with this email!", HttpStatus.CONFLICT);
        }
        User user = userRepository.save(UserRequest.convert(userRequest));
        return UserResponse.convert(user);
    }

    public UserResponse getProfile(String userId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new CommonException("User doesn't exist!", HttpStatus.NOT_FOUND)
        );
        return UserResponse.convert(user);
    }

    public Boolean verifyUser(String userId) {
        return userRepository.existsById(userId);
    }
}
