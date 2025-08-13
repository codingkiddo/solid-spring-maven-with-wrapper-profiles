package com.example.solid.api;

public record PaymentReceiptResponse(boolean success, String transactionId, String message) {}
