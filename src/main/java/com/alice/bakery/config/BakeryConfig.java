package com.alice.bakery.config;

import com.alice.bakery.util.IdGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BakeryConfig {

    @Bean
    public IdGenerator idGenerator() {
        return new IdGenerator("CAKE-ID-");
    }
}
