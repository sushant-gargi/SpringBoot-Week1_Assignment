package com.alice.bakery.service;

import com.alice.bakery.domain.CakeBaker;
import com.alice.bakery.domain.Order;
import com.alice.bakery.scope.LimitedEditionCake;
import com.alice.bakery.util.IdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class BakeryManager {

    private final CakeBaker defaultBaker;
    private final CakeBaker chocolateBaker;
    private final CakeBaker strawberryBaker;
    private final BakeryInfoService infoService;
    private final IdGenerator idGen;
    private final OvenService oven;
    private final LimitedEditionCake limited;
    private final QualityChecker qualityChecker; // optional

    @Autowired
    public BakeryManager(
            CakeBaker defaultBaker,
            @Qualifier("chocolateBaker") CakeBaker chocolateBaker,
            @Qualifier("strawberryBaker") CakeBaker strawberryBaker,
            BakeryInfoService infoService,
            IdGenerator idGen,
            OvenService oven,
            LimitedEditionCake limited,
            @Autowired(required = false) QualityChecker qualityChecker
    ) {
        this.defaultBaker = defaultBaker;
        this.chocolateBaker = chocolateBaker;
        this.strawberryBaker = strawberryBaker;
        this.infoService = infoService;
        this.idGen = idGen;
        this.oven = oven;
        this.limited = limited;
        this.qualityChecker = qualityChecker;
    }

    public void handle(Order order) {
        System.out.println("\n[MANAGER] Processing order: " + order);
        infoService.printInfo();

        if (qualityChecker != null) qualityChecker.check();
        else System.out.println("[QUALITY] Quality check disabled.");

        oven.bake();

        String type = order.getCakeType() == null ? "default" : order.getCakeType().toLowerCase();
        System.out.println("[ORDER] Order ID: " + idGen.nextId());

        switch (type) {
            case "chocolate":
                chocolateBaker.bakeCake(); break;
            case "strawberry":
                strawberryBaker.bakeCake(); break;
            case "limited":
                limited.prepare(); break;
            default:
                defaultBaker.bakeCake(); break;
        }
    }
}
