package com.rentmate.service.rental.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@FeignClient(name = "payment-service",url = "")
public interface PaymentClient {
    @PostMapping("/process")
    String processPayment(@RequestParam Long rentalId, @RequestParam BigDecimal totalPrice);

}
