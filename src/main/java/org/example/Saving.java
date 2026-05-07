package org.example;

public class Saving extends Account{
    public Saving(String userName, String password, String accountID){
        super(userName,password,accountID);
    }

    public String withdraw(double amount){
        double balance = super.getBalance();
        double newBalance = balance - amount;
        if(newBalance >= 1000){
            super.setBalance(newBalance);
            return "success";
        }else {
            return "saving-failed";
        }
    }
}
