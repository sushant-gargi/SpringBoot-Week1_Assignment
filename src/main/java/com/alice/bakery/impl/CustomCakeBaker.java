package com.alice.bakery.impl;

import com.alice.bakery.domain.CakeBaker;
import com.alice.bakery.domain.Frosting;
import com.alice.bakery.domain.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("customCakeBaker")
@Primary
public class CustomCakeBaker implements CakeBaker {

    private final Frosting frosting; // @Primary frosting
    private final Syrup syrup;

    public CustomCakeBaker(Frosting frosting,
                           @Qualifier("caramelSyrup") Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    @Override
    public void bakeCake() {
        System.out.println("[CUSTOM BAKER] Using Frosting: " + frosting.getFrostingType());
        System.out.println("[CUSTOM BAKER] Using Syrup   : " + syrup.getSyrupType());
        System.out.println("[CUSTOM BAKER] Baking... Done!");
    }
}
