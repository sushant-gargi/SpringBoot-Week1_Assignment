package com.alice.bakery.impl;

import com.alice.bakery.domain.CakeBaker;
import com.alice.bakery.domain.Frosting;
import com.alice.bakery.domain.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("strawberryBaker")
public class StrawberryCakeBaker implements CakeBaker {

    private final Frosting frosting;
    private final Syrup syrup;

    public StrawberryCakeBaker(@Qualifier("strawberryFrosting") Frosting frosting,
                               @Qualifier("strawberrySyrup") Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    @Override
    public void bakeCake() {
        System.out.println("[STRAWBERRY BAKER] Using Frosting: " + frosting.getFrostingType());
        System.out.println("[STRAWBERRY BAKER] Using Syrup   : " + syrup.getSyrupType());
        System.out.println("[STRAWBERRY BAKER] Baking... Done!");
    }
}
