package org.example;

import java.util.Scanner;


public class Main {
    static Account account;
    static Scanner sc = new Scanner(System.in);
    static boolean accountCreated = false;
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n==============================================");
            System.out.println("                 Bank System                  ");
            System.out.println("==============================================");
            System.out.println("1. Create New Account");
            System.out.println("2. View Account Balance");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Exit");
            System.out.println("==============================================");
            System.out.print("> Please enter your choice(1-5): ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:createNewAccount();break;
                case 2:accountActions("view");break;
                case 3:accountActions("deposit");break;
                case 4:accountActions("withdraw");break;
                case 5: System.exit(0);break;
                default: System.out.println("you Entered invalid value");

            }
        }
    }

    public static void accountActions(String action){
        if(accountCreated){
            System.out.println("-menu/"+action+" section");
            System.out.print("> Enter your account ID: ");
            String accountID = sc.next();
            System.out.print("> Enter your account password: ");
            String password = sc.next();

            if(account.getAccountID().equals(accountID) && account.getPassword().equals(password)){
                switch(action){
                    case "view":viewAccountBalance();break;
                    case "deposit":depositMoney();break;
                    case "withdraw":withdrawMoney();break;
                    default:System.out.println("wrong action");
                }
            }else {
                System.out.println("you Entered wrong value for something");
            }
        }else {
            System.out.println("you must first create a new account");
        }

    }

    public static void createNewAccount() {
        String accountID = String.format("IR-%010d",(long)(Math.random() * 10_000_000_000L));
        System.out.print("> Please enter your name: ");
        String name = sc.next();
        System.out.print("> please enter your password: ");
        String password = sc.next();
        System.out.print("> choose account type (1.saving - 2.checking) : ");
        int accTypeChoice = sc.nextInt();

        if(password.matches("\\d{4}") && (accTypeChoice == 1 ||  accTypeChoice == 2)) {
            accountCreated = true;
            if(accTypeChoice == 1){
                account = new Saving(name,password,accountID);
            }else{
                account = new Checking(name,password,accountID);
            }
            System.out.print("your accountID : "+accountID);
        }else{
            System.out.println("you Entered invalid value for something");
        }

    }

    public static void viewAccountBalance() {
        System.out.print("Your account balance = "+account.getBalance());
    }

    public static void depositMoney() {
        System.out.print("Enter your amount to deposit: ");
        double amount = sc.nextDouble();
        if(amount > 0){
            account.deposit(amount);
            System.out.print("your new balance = "+account.getBalance());
        }else{
            System.out.println("you Entered invalid value for amount");
        }
    }

    public static void withdrawMoney() {
        System.out.print("Enter your amount to withdraw: ");
        double amount = sc.nextDouble();
        String newBalanceStatus = account.withdraw(amount);
        if(newBalanceStatus.equals("saving-failed")){
            System.out.println("your balance cannot be less than 1000");
        }else  if(newBalanceStatus.equals("checking-failed")){
            System.out.println("insufficient balance");
        }
    }
}
