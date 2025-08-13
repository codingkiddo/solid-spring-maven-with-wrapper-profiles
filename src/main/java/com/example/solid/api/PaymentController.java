package com.example.solid.api;

import com.example.solid.app.OrderService;
import com.example.solid.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/api/orders")
public class PaymentController {
    private final OrderService service;
    public PaymentController(OrderService service) { this.service = service; }

    @PostMapping("/pay")
    @Operation(summary = "Pay an order", description = "Charges the selected payment method and notifies the customer")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Payment processed",
            content = @Content(schema = @Schema(implementation = PaymentReceiptResponse.class))),
        @ApiResponse(responseCode = "400", description = "Bad request", content = @Content),
        @ApiResponse(responseCode = "422", description = "Validation failed", content = @Content)
    })
    public ResponseEntity<PaymentReceiptResponse> pay(@Validated @RequestBody PayOrderRequest req) {
        Order order = new Order(req.orderId(), req.customerEmail(), req.customerPhone(), req.description());
        PaymentRequest pReq = new PaymentRequest(req.paymentType(), req.amountInPaise(), req.currency());
        PaymentReceipt receipt = service.process(order, pReq);
        PaymentReceiptResponse resp = new PaymentReceiptResponse(receipt.success(), receipt.transactionId(), receipt.message());
        return ResponseEntity.ok(resp);
    }
}
