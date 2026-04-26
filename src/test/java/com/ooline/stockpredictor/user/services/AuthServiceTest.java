package com.ooline.stockpredictor.user.services;

import com.ooline.stockpredictor.common.responses.ApiResponse;
import com.ooline.stockpredictor.user.dto.RegisterRequest;
import com.ooline.stockpredictor.user.dto.SubscriptionRequest;
import com.ooline.stockpredictor.user.model.User;
import com.ooline.stockpredictor.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.ooline.stockpredictor.user.dto.SubscriptionRequest;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_shouldCreateUser_whenUsernameAndEmailDoNotExist() {
        RegisterRequest request = new RegisterRequest();
        request.setUsername("ajit");
        request.setPassword("pass123");
        request.setEmail("ajit@test.com");

        User savedUser = User.builder()
                .userId(1L)
                .username("ajit")
                .password("pass123")
                .email("ajit@test.com")
                .role("USER")
                .subscription("FREE")
                .build();

        when(userRepository.findByUsername("ajit")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("ajit@test.com")).thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        ApiResponse<User> response = authService.register(request);

        assertTrue(response.isSuccess());
        assertEquals("ajit", response.getData().getUsername());
        assertEquals("USER", response.getData().getRole());
        assertEquals("FREE", response.getData().getSubscription());

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void register_shouldThrowException_whenUsernameAlreadyExists() {
        RegisterRequest request = new RegisterRequest();
        request.setUsername("ajit");
        request.setEmail("ajit@test.com");

        when(userRepository.findByUsername("ajit"))
                .thenReturn(Optional.of(new User()));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> authService.register(request)
        );

        assertEquals("Username already exists", exception.getMessage());

        verify(userRepository, never()).save(any(User.class));
    }

@Test
void updateSubscription_shouldUpdateUserSubscription() {
    User existingUser = User.builder()
            .userId(1L)
            .username("ajit")
            .email("ajit@test.com")
            .subscription("FREE")
            .build();

    User updatedUser = User.builder()
            .userId(1L)
            .username("ajit")
            .email("ajit@test.com")
            .subscription("PREMIUM")
            .build();

    when(userRepository.findById(1L)).thenReturn(Optional.of(existingUser));
    when(userRepository.save(existingUser)).thenReturn(updatedUser);

    SubscriptionRequest request = new SubscriptionRequest();
    request.setSubscription("PREMIUM");

    ApiResponse<User> response = authService.updateSubscription(1L, request);

    assertTrue(response.isSuccess());
    assertEquals("Subscription updated successfully", response.getMessage());
    assertEquals("PREMIUM", response.getData().getSubscription());

    verify(userRepository, times(1)).findById(1L);
    verify(userRepository, times(1)).save(existingUser);
}

@Test
void deleteUser_shouldDeleteUser_whenUserExists() {
    User existingUser = User.builder()
            .userId(1L)
            .username("ajit")
            .email("ajit@test.com")
            .build();

    when(userRepository.findById(1L)).thenReturn(Optional.of(existingUser));

    ApiResponse<Void> response = authService.deleteUser(1L);

    assertTrue(response.isSuccess());
    assertEquals("User deleted successfully", response.getMessage());

    verify(userRepository, times(1)).findById(1L);
    verify(userRepository, times(1)).delete(existingUser);
}

@Test
void getUserById_shouldReturnUser_whenUserExists() {
    User user = User.builder()
            .userId(1L)
            .username("ajit")
            .email("ajit@test.com")
            .build();

    when(userRepository.findById(1L)).thenReturn(Optional.of(user));

    ApiResponse<User> response = authService.getUserById(1L);

    assertTrue(response.isSuccess());
    assertEquals("User retrieved successfully", response.getMessage());
    assertEquals("ajit", response.getData().getUsername());

    verify(userRepository, times(1)).findById(1L);
}

@Test
void getUserById_shouldThrowException_whenUserNotFound() {
    when(userRepository.findById(1L)).thenReturn(Optional.empty());

    RuntimeException exception = assertThrows(
            RuntimeException.class,
            () -> authService.getUserById(1L)
    );

    assertEquals("User not found", exception.getMessage());

    verify(userRepository, times(1)).findById(1L);
}
}