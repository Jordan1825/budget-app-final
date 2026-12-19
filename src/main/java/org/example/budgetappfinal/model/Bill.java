package org.example.budgetappfinal.model;

public class Bill extends Transaction {
    private Category category;
    public Bill(String label, double amount, Category category){
        super(label, amount);
        this.category = category;

    }
    public Category getCategory() {
        return category;


    }
    @Override
    public double getNet() {
        return -getAmount();
    }
}


