package com.ooline.stockpredictor.user.controller;

import com.ooline.stockpredictor.user.dto.RegisterRequest;
import com.ooline.stockpredictor.user.model.User;
import com.ooline.stockpredictor.user.services.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;

import static org.mockito.Mockito.*;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import com.ooline.stockpredictor.common.responses.ApiResponse;;

@WebMvcTest(AuthController.class)
@AutoConfigureMockMvc(addFilters = false)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void register_shouldReturnUser() throws Exception {

        RegisterRequest request = new RegisterRequest();
        request.setUsername("ajit");
        request.setPassword("pass123");
        request.setFirstName("Ajit");
        request.setLastName("Kumar");
        request.setEmail("ajit@test.com");

        User user = User.builder()
                .userId(1L)
                .username("ajit")
                .firstName("Ajit")
                .lastName("Kumar")
                .email("ajit@test.com")
                .build();

        when(authService.register(any())).thenReturn(
                new ApiResponse<>("success", true, user)
        );

        mockMvc.perform(post("/users/register")
        .contentType("application/json")
        .content(objectMapper.writeValueAsString(request)))
        .andDo(print())
        .andExpect(status().isCreated());
    }
}