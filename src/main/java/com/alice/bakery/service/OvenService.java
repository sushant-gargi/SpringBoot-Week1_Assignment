package com.alice.bakery.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class OvenService {
    public OvenService() { System.out.println("[OVEN] OvenService constructed"); }

    @PostConstruct
    public void heat() { System.out.println("[OVEN] @PostConstruct → Oven heating..."); }

    public void bake() { System.out.println("[OVEN] Baking in oven..."); }
}
