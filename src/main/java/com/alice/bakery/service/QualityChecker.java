package com.alice.bakery.service;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "bakery.quality-check.enabled", havingValue = "true")
public class QualityChecker {
    public void check() {
        System.out.println("[QUALITY] QualityChecker: ingredients verified");
    }
}
