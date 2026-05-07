package org.example;

public abstract class Account {
    private double balance;
    private String name;
    private String password;
    private String accountID;

    public Account(String name, String password, String accountID) {
        this.name = name;
        this.password = password;
        this.accountID = accountID;
    }

    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getAccountID() {
        return accountID;
    }


}
