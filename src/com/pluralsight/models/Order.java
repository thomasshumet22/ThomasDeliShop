package com.pluralsight.models;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<Sandwich> sandwiches = new ArrayList<>();
    private final List<Drink> drinks = new ArrayList<>();
    private final List<Chips> chips = new ArrayList<>();

    public void addSandwich(Sandwich s) { sandwiches.add(s); }
    public void addDrink(Drink d) { drinks.add(d); }
    public void addChips(Chips c) { chips.add(c); }

    public double getTotal() {
        double total = 0.0;
        for (Sandwich s : sandwiches) total += s.getPrice();
        for (Drink d : drinks) total += d.getPrice();
        for (Chips c : chips) total += c.getPrice();
        return total;
    }

    public String getOrderSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== ORDER SUMMARY =====\n");

        if (sandwiches.isEmpty() && drinks.isEmpty() && chips.isEmpty()) {
            sb.append("(no items)\n");
        } else {
            int n = 1;
            for (Sandwich s : sandwiches) {
                sb.append("Sandwich ").append(n++).append(":\n")
                        .append(s.getSummary()).append("\n");
            }
            n = 1;
            for (Drink d : drinks) {
                sb.append("Drink ").append(n++).append(": ")
                        .append(d.getSummary()).append("\n");
            }
            n = 1;
            for (Chips c : chips) {
                sb.append("Chips ").append(n++).append(": ")
                        .append(c.getSummary()).append("\n");
            }
        }

        sb.append("-------------------------\n");
        sb.append(String.format("TOTAL: $%.2f%n", getTotal()));
        return sb.toString();
    }
}
