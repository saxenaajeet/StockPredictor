package com.ooline.stockpredictor.user.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ooline.stockpredictor.user.repository.UserRepository;
import com.ooline.stockpredictor.user.dto.RegisterRequest;
import com.ooline.stockpredictor.user.dto.SubscriptionRequest;

import java.time.LocalDateTime;
import com.ooline.stockpredictor.user.model.User;
import com.ooline.stockpredictor.common.exception.DuplicateUserException;
import com.ooline.stockpredictor.common.exception.UserNotFoundException;
import com.ooline.stockpredictor.common.responses.ApiResponse;


@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;


    public ApiResponse<User> register(RegisterRequest request) {

        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new DuplicateUserException("Username already exists");
        }

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateUserException("Email already exists");
        }

        User newUser = User.builder()
                .username(request.getUsername())
                .password(request.getPassword())
                .email(request.getEmail())
                .role("USER")
                .subscription("FREE")
                .createdDateTime(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(newUser);

        return ApiResponse.success(savedUser);
    }

    public ApiResponse<User> getUserById(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException("User not found"));
        return new ApiResponse<>("User retrieved successfully", true, user);
    }

    public ApiResponse<User> updateSubscription(Long userId, SubscriptionRequest request) {
    User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
    user.setSubscription(request.getSubscription());
    User updatedUser = userRepository.save(user);
    return new ApiResponse<>("Subscription updated successfully", true, updatedUser);
    }

    public ApiResponse<Void> deleteUser(Long userId) {
    User user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException("User not found"));
    userRepository.delete(user);
    return new ApiResponse<>("User deleted successfully", true);
    }
    
}
