package com.example.solid.domain;
public record PaymentRequest(PaymentType type, long amountInPaise, String currency) {}
