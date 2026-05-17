package com.cart_service.fiegn;

import com.cart_service.entity.Cart;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "cart-service")
public interface CartFeignClient {

    @GetMapping("/api/v1/cart")
    Cart getCartByUuid(@RequestHeader("X-CART-ID") String uuid);
}