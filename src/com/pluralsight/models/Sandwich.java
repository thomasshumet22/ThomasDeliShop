package com.pluralsight.models;

import java.util.ArrayList;
import java.util.List;

public class Sandwich {

    // Basic selections
    private String breadType;     // "white", "wheat", "rye", "wrap"
    private int sizeInInches;     // 4, 8, or 12
    private boolean toasted;


    private final List<String> meats = new ArrayList<>();
    private final List<Boolean> meatsExtra = new ArrayList<>();
    private final List<String> cheeses = new ArrayList<>();
    private final List<Boolean> cheesesExtra = new ArrayList<>();

    private final List<String> regularToppings = new ArrayList<>();
    private final List<String> sauces = new ArrayList<>();

    private double price;

    public Sandwich(String breadType, int sizeInInches, boolean toasted) {
        this.breadType = breadType;
        this.sizeInInches = sizeInInches;
        this.toasted = toasted;
        this.price = basePriceForSize(sizeInInches); // start with base price by size
    }


    public void addMeat(String meatName, boolean extra) {
        meats.add(cap(meatName));
        meatsExtra.add(extra);

        price += meatPriceForSize(sizeInInches);
        if (extra) {
            price += extraMeatPriceForSize(sizeInInches);
        }
    }


    public void addCheese(String cheeseName, boolean extra) {
        cheeses.add(cap(cheeseName));
        cheesesExtra.add(extra);

        price += cheesePriceForSize(sizeInInches);
        if (extra) {
            price += extraCheesePriceForSize(sizeInInches);
        }
    }


    public void addRegularTopping(String toppingName) {
        regularToppings.add(cap(toppingName));
    }


    public void addSauce(String sauceName) {
        sauces.add(cap(sauceName));
    }


    private double basePriceForSize(int size) {
        if (size == 4)  return 5.50;
        if (size == 8)  return 7.00;
        if (size == 12) return 8.50;
        return 0.0; // fallback
    }

    private double meatPriceForSize(int size) {
        if (size == 4)  return 1.00;
        if (size == 8)  return 2.00;
        if (size == 12) return 3.00;
        return 0.0;
    }

    private double extraMeatPriceForSize(int size) {
        if (size == 4)  return 0.50;
        if (size == 8)  return 1.00;
        if (size == 12) return 1.50;
        return 0.0;
    }

    private double cheesePriceForSize(int size) {
        if (size == 4)  return 0.75;
        if (size == 8)  return 1.50;
        if (size == 12) return 2.25;
        return 0.0;
    }

    private double extraCheesePriceForSize(int size) {
        if (size == 4)  return 0.30;
        if (size == 8)  return 0.60;
        if (size == 12) return 0.90;
        return 0.0;
    }

    // ---------------------------
    // Output helpers
    // ---------------------------

    public double getPrice() {
        return price;
    }

    public String getSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%d\" %s%s - $%.2f",
                sizeInInches,
                cap(breadType),
                toasted ? " (toasted)" : "",
                price));

        if (!meats.isEmpty()) {
            sb.append("\n   Meats: ");
            for (int i = 0; i < meats.size(); i++) {
                sb.append(meats.get(i));
                if (Boolean.TRUE.equals(meatsExtra.get(i))) sb.append(" (extra)");
                if (i < meats.size() - 1) sb.append(", ");
            }
        }

        if (!cheeses.isEmpty()) {
            sb.append("\n   Cheeses: ");
            for (int i = 0; i < cheeses.size(); i++) {
                sb.append(cheeses.get(i));
                if (Boolean.TRUE.equals(cheesesExtra.get(i))) sb.append(" (extra)");
                if (i < cheeses.size() - 1) sb.append(", ");
            }
        }

        if (!regularToppings.isEmpty()) {
            sb.append("\n   Toppings: ");
            for (int i = 0; i < regularToppings.size(); i++) {
                sb.append(regularToppings.get(i));
                if (i < regularToppings.size() - 1) sb.append(", ");
            }
        }

        if (!sauces.isEmpty()) {
            sb.append("\n   Sauces: ");
            for (int i = 0; i < sauces.size(); i++) {
                sb.append(sauces.get(i));
                if (i < sauces.size() - 1) sb.append(", ");
            }
        }

        return sb.toString();
    }


    private String cap(String s) {
        if (s == null || s.isEmpty()) return s;
        String t = s.trim();
        if (t.length() == 1) return t.toUpperCase();
        return t.substring(0,1).toUpperCase() + t.substring(1).toLowerCase();
    }

    public String getBreadType() { return breadType; }
    public int getSizeInInches() { return sizeInInches; }
    public boolean isToasted() { return toasted; }
    public List<String> getRegularToppings() { return new ArrayList<>(regularToppings); }
    public List<String> getSauces() { return new ArrayList<>(sauces); }
}
