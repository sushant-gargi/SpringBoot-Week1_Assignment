package com.alice.bakery.impl;

import com.alice.bakery.domain.Frosting;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("chocolateFrosting")
@Primary
public class ChocolateFrosting implements Frosting {
    @Override
    public String getFrostingType() {
        return "Chocolate Frosting";
    }
}
