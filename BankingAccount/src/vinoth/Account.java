package vinoth;

import java.util.ArrayList;

public class Account {

    private long accno;
    private String accName;
    private String bankName;
    private String branch;
    private double balance;

    private ArrayList<Transaction> transactions = new ArrayList<>();

    // Constructor
    public Account(long accno, String accName, String bankName,
                   String branch, double balance) {

        this.accno = accno;
        this.accName = accName;
        this.bankName = bankName;
        this.branch = branch;
        this.balance = balance;
    }

    // Getters
    public long getAccno() {
        return accno;
    }

    public String getAccName() {
        return accName;
    }

    public String getBankName() {
        return bankName;
    }

    public String getBranch() {
        return branch;
    }

    public double getBalance() {
        return balance;
    }

    // Setters
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add(new Transaction("Deposit", amount));
            System.out.println("Deposit successful");
        } else {
            System.out.println("Invalid amount");
        }
    }

    // Withdrawal
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactions.add(new Transaction("Withdrawal", amount));
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Invalid amount or insufficient balance");
        }
    }

    // Display account details
    public void displayAccount() {
        System.out.println("Account Number: " + accno);
        System.out.println("Name: " + accName);
        System.out.println("Bank: " + bankName);
        System.out.println("Branch: " + branch);
        System.out.println("Balance: " + balance);
    }

    // Display all transactions
    public void displayTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available");
            return;
        }

        for (Transaction t : transactions) {
            t.displayTransaction();
        }
    }

    // Display last five transactions
    public void displayLastFiveTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available");
            return;
        }

        int start = Math.max(0, transactions.size() - 5);

        for (int i = start; i < transactions.size(); i++) {
            transactions.get(i).displayTransaction();
        }
    }

    // Methods for fund transfer
    public boolean hasSufficientBalance(double amount) {
        return amount > 0 && balance >= amount;
    }

    public void debit(double amount) {
        balance -= amount;
        transactions.add(new Transaction("Transfer Sent", amount));
    }

    public void credit(double amount) {
        balance += amount;
        transactions.add(new Transaction("Transfer Received", amount));
    }
}

