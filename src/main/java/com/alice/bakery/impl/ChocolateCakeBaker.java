package com.alice.bakery.impl;

import com.alice.bakery.domain.CakeBaker;
import com.alice.bakery.domain.Frosting;
import com.alice.bakery.domain.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("chocolateBaker")
public class ChocolateCakeBaker implements CakeBaker {

    private final Frosting frosting;
    private final Syrup syrup;

    public ChocolateCakeBaker(@Qualifier("chocolateFrosting") Frosting frosting,
                              @Qualifier("caramelSyrup") Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }

    @Override
    public void bakeCake() {
        System.out.println("[CHOCOLATE BAKER] Using Frosting: " + frosting.getFrostingType());
        System.out.println("[CHOCOLATE BAKER] Using Syrup   : " + syrup.getSyrupType());
        System.out.println("[CHOCOLATE BAKER] Baking... Done!");
    }
}
