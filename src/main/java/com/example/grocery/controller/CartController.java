package com.example.grocery.controller;

import com.example.grocery.dto.AddToCartRequest;
import com.example.grocery.dto.UpdateQtyRequest;
import com.example.grocery.entity.CartItem;
import com.example.grocery.service.CartService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin
public class CartController {

    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(@PathVariable Long userId) {
        return service.getCart(userId);
    }

    @PostMapping("/add")
    public CartItem add(@Valid @RequestBody AddToCartRequest req) {
        return service.addToCart(req.getUserId(), req.getProductId(), req.getQuantity());
    }

    @PostMapping("/update")
    public CartItem update(@Valid @RequestBody UpdateQtyRequest req) {
        return service.updateQuantity(req.getCartItemId(), req.getQuantity());
    }

    @DeleteMapping("/item/{cartItemId}")
    public void remove(@PathVariable Long cartItemId) {
        service.removeItem(cartItemId);
    }

    @DeleteMapping("/clear/{userId}")
    public void clear(@PathVariable Long userId) {
        service.clearCart(userId);
    }
}
