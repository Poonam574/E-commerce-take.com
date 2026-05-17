package com.payment_service.clinet;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(name = "cart-service")
public interface OrderClient {
    @PutMapping("/{orderId}")
    public ResponseEntity<String> updateOrderstatus(
            @PathVariable long id
    );
}
