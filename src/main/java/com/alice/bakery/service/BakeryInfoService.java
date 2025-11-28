package com.alice.bakery.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BakeryInfoService {

    @Value("${bakery.owner}")
    private String owner;

    @Value("${bakery.special.flavor}")
    private String special;

    public void printInfo() {
        System.out.println("[INFO] Owner: " + owner + " | Special: " + special);
    }
}
