package com.alice.bakery.util;

public class IdGenerator {
    private final String prefix;
    private int counter = 1;

    public IdGenerator(String prefix) { this.prefix = prefix; }
    public String nextId() { return prefix + (counter++); }
}
