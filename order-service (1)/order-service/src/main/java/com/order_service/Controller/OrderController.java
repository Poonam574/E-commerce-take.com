package com.order_service.Controller;

import com.order_service.entity.Order;
import com.order_service.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create")
    public ResponseEntity<Order> createOrder(
            @RequestHeader("X-CART-ID") String uuid
    ) {

        Order order = orderService.createOrder(uuid);

        return ResponseEntity.ok(order);
    }
}