package org.example;

public class Checking extends Account{
    public Checking(String userName, String password, String accountID){
        super(userName,password,accountID);
    }

    @Override
    public void withdraw(double amount) {
        double balance = super.getBalance();
        if(balance >= (amount+500)){
            super.setBalance(balance - (amount + 500));
        }else {
            System.out.println("Insufficient balance");
        }
    }
}
