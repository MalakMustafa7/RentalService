package com.rentmate.service.rental.service;

import com.rentmate.service.rental.domain.dto.DeliveryRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;

@FeignClient(name ="deliver-service",url = "")
public interface DeliveryClient {
    @PostMapping("/process")
    String processDelivery(@RequestBody DeliveryRequestDTO deliveryRequestDTO);

}
