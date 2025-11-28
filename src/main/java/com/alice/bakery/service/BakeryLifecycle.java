package com.alice.bakery.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class BakeryLifecycle {

    public BakeryLifecycle() {
        System.out.println("[LIFECYCLE] BakeryLifecycle constructed");
    }

    @PostConstruct
    public void open() {
        System.out.println("[LIFECYCLE] @PostConstruct → Bakery opening: warming ovens");
    }

    @PreDestroy
    public void close() {
        System.out.println("[LIFECYCLE] @PreDestroy → Bakery closing: cleaning ovens");
    }
}
