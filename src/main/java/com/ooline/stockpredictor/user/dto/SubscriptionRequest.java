package com.ooline.stockpredictor.user.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubscriptionRequest {

    @NotBlank(message = "Subscription cannot be empty")
    private String subscription;
}