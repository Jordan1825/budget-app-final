package org.example.budgetappfinal.model;

public abstract class Transaction {
    private String label;
    private double amount;


    public Transaction(String label, double amount) {
        this.amount = amount;
        this.label = label;


    }

    public String getLabel() {
            return label;
        }
    public double getAmount(){
        return amount;
    }

    public abstract double getNet();

}