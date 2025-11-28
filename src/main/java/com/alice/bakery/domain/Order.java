package com.alice.bakery.domain;

public class Order {
    private final String customerName;
    private final String cakeType;

    public Order(String customerName, String cakeType) {
        this.customerName = customerName;
        this.cakeType = cakeType;
    }
    public String getCustomerName() { return customerName; }
    public String getCakeType() { return cakeType; }
    @Override public String toString() { return customerName + " -> " + cakeType; }
}
