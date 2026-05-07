package org.example;

public class Checking extends Account{
    public Checking(String userName, String password, String accountID){
        super(userName,password,accountID);
    }

    @Override
    public String withdraw(double amount) {
        double balance = super.getBalance();
        double newBalance = balance - (amount+500);
        if(newBalance > 0){
            super.setBalance(newBalance);
            return "success";
        }else {
            return "checking-failed";
        }
    }
}
