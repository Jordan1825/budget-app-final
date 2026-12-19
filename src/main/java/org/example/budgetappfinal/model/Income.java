package org.example.budgetappfinal.model;

public class Income extends Transaction {
    public Income(String label, double amount) {
        super(label, amount);

    }
    @Override
    public double getNet(){
        return getAmount();
    }
}




