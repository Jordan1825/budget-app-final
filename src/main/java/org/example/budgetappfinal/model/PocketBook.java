package org.example.budgetappfinal.model;
import java.util.ArrayList;
import java.util.List;

public class PocketBook {


    private List<Transaction> transactions = new ArrayList<>(); //this too
    private List<Allocation> allocations = new ArrayList<>();  //fields use nouns for names like these
    public void addTransact(Transaction transaction){
        transactions.add(transaction);
    }
    public void addAllocate(Allocation allocation){ // method name and a parameter
        allocations.add(allocation);
    }

    public double getTotalIncome() {
        double gross = 0;
        for (Transaction transaction : transactions) {
            if (transaction instanceof Income) {
                gross += transaction.getAmount();
            }
        }
        return gross;
    }

    public double getBillTotal() {
        double total = 0;
        for (Allocation allocation : allocations) {
                total += allocation.getAmount();
            }
        return total;
    }

    public double getPendingIncome() {
        return getTotalIncome() - getBillTotal();
    }

}














