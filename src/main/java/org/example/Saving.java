package org.example;

public class Saving extends Account{
    public Saving(String userName, String password, String accountID){
        super(userName,password,accountID);
    }

    public void withdraw(double amount){
        double balance = super.getBalance();
        if(balance >= amount && balance > 1000){
            super.setBalance(balance - amount);
        }
    }
}
