package com.ooline.stockpredictor.user.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ooline.stockpredictor.user.services.AuthService;

import jakarta.validation.Valid;

import com.ooline.stockpredictor.user.model.User;
import com.ooline.stockpredictor.common.responses.ApiResponse;
import com.ooline.stockpredictor.user.dto.RegisterRequest;
import com.ooline.stockpredictor.user.dto.SubscriptionRequest;


@RestController
@RequestMapping("/users")
public class AuthController {

    @Autowired
    private AuthService authService;

   @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> register(@Valid @RequestBody RegisterRequest entity) {
    ApiResponse<User> response = authService.register(entity);
    return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<User>> getUserById(@PathVariable Long userId) {
    ApiResponse<User> response = authService.getUserById(userId);
    return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{userId}/subscription")
    public ResponseEntity<ApiResponse<User>> updateSubscription(@PathVariable Long userId, @Valid @RequestBody SubscriptionRequest subscription) {
    ApiResponse<User> response = authService.updateSubscription(userId, subscription);
    return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long userId) {
    authService.deleteUser(userId);
    return ResponseEntity.ok(new ApiResponse<>("User deleted successfully", true));
    }
    
}
