package com.cart_service.service;

import com.cart_service.dto.AddToCartRequest;
import com.cart_service.entity.Cart;
import com.cart_service.entity.CartItem;
import com.cart_service.repository.CartRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Transactional
@Service
public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public Cart addToCart(String uuid, AddToCartRequest request) {

        Cart cart;

        // 1. Create or fetch cart
        if (uuid == null || uuid.isEmpty()) {
            uuid = UUID.randomUUID().toString();
            cart = new Cart();
            cart.setUuid(uuid);
        } else {
            String finalUuid = uuid;
            cart = cartRepository.findByUuid(uuid)
                    .orElseGet(() -> {
                        Cart c = new Cart();
                        c.setUuid(finalUuid);
                        return c;
                    });
        }

        // 2. find existing item
        Optional<CartItem> existingItem = cart.getItems()
                .stream()
                .filter(i -> i.getProductId().equals(request.getProductId()))
                .findFirst();

        // 3. update or add
        if (existingItem.isPresent()) {

            CartItem item = existingItem.get();

            int oldQty = item.getQuantity() == null ? 0 : item.getQuantity();
            int newQty = request.getQuantity() == null ? 1 : request.getQuantity();

            item.setQuantity(oldQty + newQty);

        } else {

            CartItem newItem = new CartItem();
            newItem.setProductId(request.getProductId());
            newItem.setBrandId(request.getBrandId());

            newItem.setQuantity(
                    request.getQuantity() == null ? 1 : request.getQuantity()
            );

            newItem.setPrice(
                    request.getPrice() == null ? BigDecimal.ZERO : request.getPrice()
            );

            newItem.setCart(cart);

            cart.getItems().add(newItem);
        }

        return cartRepository.save(cart);
    }
    public Cart getCartByUuid(String uuid) {

        return cartRepository.findByUuid(uuid)
                .orElseGet(() -> {
                    Cart cart = new Cart();
                    cart.setUuid(uuid);
                    return cartRepository.save(cart);
                });
    }
}