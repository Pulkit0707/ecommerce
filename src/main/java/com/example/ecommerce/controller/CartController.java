package com.example.ecommerce.controller;

import com.example.ecommerce.entity.Cart;
import com.example.ecommerce.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@PreAuthorize("hasRole('BUYER')")
public class CartController {
    @Autowired
    private CartService cartService;

    @GetMapping
    public Cart getCart() {
        return cartService.getCurrentUserCart();
    }

    @PostMapping("/items")
    public Cart addToCart(@RequestParam Long productId, @RequestParam Integer quantity) {
        return cartService.addToCart(productId, quantity);
    }

    @PutMapping("/items/{itemId}")
    public Cart updateCartItem(@PathVariable Long itemId, @RequestParam Integer quantity) {
        return cartService.updateCartItemQuantity(itemId, quantity);
    }

    @DeleteMapping("/items/{itemId}")
    public Cart removeFromCart(@PathVariable Long itemId) {
        return cartService.removeFromCart(itemId);
    }

    @DeleteMapping("/clear")
    public void clearCart() {
        cartService.clearCart();
    }
}
