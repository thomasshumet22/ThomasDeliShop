package com.pluralsight.models;

public class Chips {
    private String type;

    public Chips(String type) {
        this.type = type;
    }

    public double getPrice() { return 1.50; }

    public String getSummary() {
        return String.format("%s chips - $%.2f", cap(type), getPrice());
    }

    private String cap(String t) {
        if (t == null || t.isEmpty()) return t;
        t = t.trim();
        return t.substring(0,1).toUpperCase() + t.substring(1).toLowerCase();
    }
}
