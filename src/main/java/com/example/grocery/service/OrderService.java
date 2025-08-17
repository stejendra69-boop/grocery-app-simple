package com.example.grocery.service;

import com.example.grocery.entity.Order;
import com.example.grocery.entity.Product;
import com.example.grocery.entity.CartItem;
import com.example.grocery.repository.OrderRepository;
import com.example.grocery.repository.ProductRepository;
import com.example.grocery.repository.CartItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final CartItemRepository cartRepo;

    public OrderService(OrderRepository orderRepo, ProductRepository productRepo, CartItemRepository cartRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.cartRepo = cartRepo;
    }

    public List<Order> getOrdersForUser(Long userId) {
        return orderRepo.findByUserId(userId);
    }

    @Transactional
    public Order checkout(Long userId) {
        List<CartItem> items = cartRepo.findByUserId(userId);
        if (items.isEmpty()) throw new RuntimeException("Cart is empty");

        double total = 0.0;
        for (CartItem ci : items) {
            Product p = productRepo.findById(ci.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found: " + ci.getProductId()));
            if (p.getStockQty() < ci.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product " + p.getName());
            }
            total += p.getPrice() * ci.getQuantity();
        }

        // reduce stock
        for (CartItem ci : items) {
            Product p = productRepo.findById(ci.getProductId()).orElseThrow();
            p.setStockQty(p.getStockQty() - ci.getQuantity());
            productRepo.save(p);
        }

        Order order = new Order();
        order.setUserId(userId);
        order.setTotalAmount(total);
        order.setStatus("CONFIRMED");
        Order saved = orderRepo.save(order);

        // clear cart
        cartRepo.deleteByUserId(userId);

        return saved;
    }
}
