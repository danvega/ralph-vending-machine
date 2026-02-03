package dev.danvega;

import java.util.ArrayList;
import java.util.List;

public class VendingMachine {
    private double balance;
    private final List<Slot> slots;

    public VendingMachine() {
        this.balance = 0.0;
        this.slots = new ArrayList<>();
        loadInventory();
    }

    private void loadInventory() {
        slots.add(new Slot(Product.COLA, 10));
        slots.add(new Slot(Product.DIET_COLA, 10));
        slots.add(new Slot(Product.WATER, 10));
        slots.add(new Slot(Product.ORANGE_JUICE, 10));
        slots.add(new Slot(Product.CHIPS, 10));
        slots.add(new Slot(Product.CANDY_BAR, 10));
        slots.add(new Slot(Product.GUM, 10));
    }

    public List<Slot> getSlots() {
        return new ArrayList<>(slots);
    }

    public void insertMoney(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public double collectChange() {
        double change = balance;
        balance = 0.0;
        return change;
    }
}
