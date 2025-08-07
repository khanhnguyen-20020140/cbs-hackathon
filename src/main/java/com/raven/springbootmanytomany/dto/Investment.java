package com.raven.springbootmanytomany.dto;

public class Investment {
    private String name;
    private String attribute;
    private String rate;

    public Investment() {}

    public Investment(String name, String attribute, String rate) {
        this.name = name;
        this.attribute = attribute;
        this.rate = rate;
    }

    public String getName() {
        return name;
    }

    public String getAttribute() {
        return attribute;
    }

    public String getRate() {
        return rate;
    }

    @Override
    public String toString() {
        return "Investment{name='" + name + "', attribute='" + attribute + "', rate='" + rate + "'}";
    }
}
