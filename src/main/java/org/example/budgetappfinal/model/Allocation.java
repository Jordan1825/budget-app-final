package org.example.budgetappfinal.model;

public class Allocation {
    private Category category;
    private double amount;

    public Allocation(double amount, Category category){
        this.amount = amount;
        this.category = category;
    }

    public void setAmount(double amount){
        this.amount = amount;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
    public Category getCategory(){
        return category;
    }
    public double getAmount(){
        return amount;
    }
}



