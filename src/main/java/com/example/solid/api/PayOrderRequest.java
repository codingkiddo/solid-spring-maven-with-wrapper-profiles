package com.example.solid.api;

import com.example.solid.domain.PaymentType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PayOrderRequest(
        @NotBlank String orderId,
        @NotBlank String customerEmail,
        @NotBlank String customerPhone,
        @NotBlank String description,
        @NotNull PaymentType paymentType,
        @Min(1) long amountInPaise,
        @NotBlank String currency
) {}
