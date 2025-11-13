package com.pluralsight.models;

public class Drink {
    private String size;   // "Small", "Medium", "Large"
    private String flavor;

    public Drink(String size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    public double getPrice() {
        String s = size.trim().toLowerCase();
        if (s.startsWith("s")) return 2.00;
        if (s.startsWith("m")) return 2.50;
        return 3.00; // Large default
    }

    public String getSummary() {
        return String.format("%s drink (%s) - $%.2f", cap(size), cap(flavor), getPrice());
    }

    private String cap(String t) {
        if (t == null || t.isEmpty()) return t;
        t = t.trim();
        return t.substring(0,1).toUpperCase() + t.substring(1).toLowerCase();
    }
}
