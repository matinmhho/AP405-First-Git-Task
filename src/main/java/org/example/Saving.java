package org.example;

public class Saving extends Account{
    public Saving(String userName, String password, String accountID){
        super(userName,password,accountID);
    }

    public void withdraw(double amount){
        double balance = super.getBalance();
        if(balance >= amount && (balance-amount) >= 1000){
            super.setBalance(balance - amount);
        }else {
            System.out.print("your balance will be less than 1000");
        }
    }
}
