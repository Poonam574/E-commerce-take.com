package com.order_service.dto;

import java.math.BigDecimal;
import java.util.List;

public class CartDto {

    private Long id;
    private String uuid;
    private Long userId;
    private List<CartItemDto> items;

    public Long getId() {
        return id;
    }

    public String getUuid() {
        return uuid;
    }

    public Long getUserId() {
        return userId;
    }

    public List<CartItemDto> getItems() {
        return items;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setItems(List<CartItemDto> items) {
        this.items = items;
    }
}