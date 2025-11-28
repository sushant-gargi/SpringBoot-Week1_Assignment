package com.alice.bakery.service;

import com.alice.bakery.domain.Order;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class OrderRepository {
    private final List<Order> list = new ArrayList<>();
    public void save(Order o) { list.add(o); }
    public List<Order> all() { return List.copyOf(list); }
    public int count() { return list.size(); }
}
