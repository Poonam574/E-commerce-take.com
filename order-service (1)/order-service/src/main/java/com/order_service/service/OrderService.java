package com.order_service.service;

import com.order_service.dto.CartDto;
import com.order_service.dto.CartItemDto;
import com.order_service.entity.Order;
import com.order_service.entity.OrderItem;
import com.order_service.fiegn.CartFeignClient;
import com.order_service.repository.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CartFeignClient cartFeignClient;

    public OrderService(OrderRepository orderRepository,
                        CartFeignClient cartFeignClient) {
        this.orderRepository = orderRepository;
        this.cartFeignClient = cartFeignClient;
    }

    @Transactional
    public Order createOrder(String uuid) {

        CartDto cart = cartFeignClient.getCart(uuid);

        Order order = new Order();

        order.setCartUuid(uuid);
        order.setUserId(cart.getUserId());
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus("PENDING");

        BigDecimal total = BigDecimal.ZERO;

        for (CartItemDto itemDto : cart.getItems()) {

            OrderItem item = new OrderItem();

            item.setProductId(itemDto.getProductId());
            item.setBrandId(itemDto.getBrandId());
            item.setQuantity(itemDto.getQuantity());
            item.setPrice(itemDto.getPrice());

            item.setOrder(order);

            order.getItems().add(item);

            total = total.add(
                    itemDto.getPrice()
                            .multiply(
                                    BigDecimal.valueOf(itemDto.getQuantity())
                            )
            );
        }

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }
}