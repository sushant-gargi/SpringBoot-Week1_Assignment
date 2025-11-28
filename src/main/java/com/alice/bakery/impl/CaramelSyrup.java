package com.alice.bakery.impl;

import com.alice.bakery.domain.Syrup;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("caramelSyrup")
@Primary
public class CaramelSyrup implements Syrup {
    @Override
    public String getSyrupType() {
        return "Caramel Syrup";
    }
}
