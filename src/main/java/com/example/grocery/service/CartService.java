package com.example.grocery.service;

import com.example.grocery.entity.CartItem;
import com.example.grocery.repository.CartItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CartService {
    private final CartItemRepository repo;

    public CartService(CartItemRepository repo) {
        this.repo = repo;
    }

    public List<CartItem> getCart(Long userId) { return repo.findByUserId(userId); }

    @Transactional
    public CartItem addToCart(Long userId, Long productId, Integer qty) {
        return repo.findByUserIdAndProductId(userId, productId)
                .map(item -> { item.setQuantity(item.getQuantity() + qty); return repo.save(item); })
                .orElseGet(() -> {
                    CartItem item = new CartItem();
                    item.setUserId(userId);
                    item.setProductId(productId);
                    item.setQuantity(qty);
                    return repo.save(item);
                });
    }

    public CartItem updateQuantity(Long cartItemId, Integer qty) {
        return repo.findById(cartItemId).map(ci -> { ci.setQuantity(qty); return repo.save(ci); })
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
    }

    public void removeItem(Long cartItemId) { repo.deleteById(cartItemId); }

    @Transactional
    public void clearCart(Long userId) { repo.deleteByUserId(userId); }
}
