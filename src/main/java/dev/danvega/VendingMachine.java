package dev.danvega;

public class VendingMachine {
    private double balance;

    public VendingMachine() {
        this.balance = 0.0;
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
