package com.alice.bakery.impl;

import org.springframework.stereotype.Component;

@Component("sprinklesTopping")
public class SprinklesTopping {
    public String getTopping() { return "Sprinkles"; }
}
