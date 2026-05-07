package org.example;

public abstract class Account {
    private String userName = null;
    private String password = null;
    private String accountID = null;
    private double balance = 0;

    public Account(String userName, String password, String accountID) {
        this.userName = userName;
        this.password = password;
        this.accountID = accountID;
    }

    public double getBalance() {
        return balance;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public String getAccountID() {
        return accountID;
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }
    public abstract String withdraw(double amount);
}
