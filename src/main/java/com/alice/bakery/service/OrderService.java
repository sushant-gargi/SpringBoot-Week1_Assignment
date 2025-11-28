package com.alice.bakery.service;

import com.alice.bakery.domain.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderService {

    private final OrderRepository repo;
    private final BakeryManager manager;

    public OrderService(OrderRepository repo, BakeryManager manager) {
        this.repo = repo;
        this.manager = manager;
    }

    public void placeOrder(String customer, String cakeType) {
        Order o = new Order(customer, cakeType);
        repo.save(o);
        manager.handle(o);
    }

    public void printOrderSummary() {
        System.out.println("\n[SUMMARY] total orders: " + repo.count());
        repo.all().forEach(o -> System.out.println("  - " + o));
    }
}
