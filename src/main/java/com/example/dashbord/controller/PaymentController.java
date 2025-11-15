package com.example.dashbord.controller;

import com.example.dashbord.service.PaymentService;
import com.example.dashbord.model.OrderResponse;
import com.razorpay.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;   // ✔ IMPORTANT
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Value("${razorpay.key_id}")   // ✔ Now this works
    private String keyId;

    @PostMapping("/create-order")
    public OrderResponse createOrder(@RequestBody Map<String, Integer> data) throws Exception {
        int amount = data.get("amount");

        Order order = paymentService.createOrder(amount);

        return new OrderResponse(order.get("id"), keyId);
    }

    @PostMapping("/verify-payment")
    public String verifyPayment(@RequestBody Map<String, String> data) {

        String orderId = data.get("orderId");
        String paymentId = data.get("paymentId");
        String signature = data.get("signature");

        boolean verified = paymentService.verifySignature(orderId, paymentId, signature);

        return verified ? "Payment Successful" : "Payment Failed";
    }
}
