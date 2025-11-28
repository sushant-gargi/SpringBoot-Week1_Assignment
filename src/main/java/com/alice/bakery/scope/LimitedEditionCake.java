package com.alice.bakery.scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class LimitedEditionCake {
    public LimitedEditionCake() {
        System.out.println("[LIMITED] New LimitedEditionCake instance created: " + this);
    }

    public void prepare() {
        System.out.println("[LIMITED] Preparing limited edition cake: " + this);
    }
}
