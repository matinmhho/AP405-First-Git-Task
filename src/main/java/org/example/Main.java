package org.example;

import java.util.Scanner;
import java.util.Random;


public class Main {
    static Account account;
    static Scanner sc = new Scanner(System.in);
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
                case 1:createNewAccount();
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    System.exit(0);
                default:
                    System.out.println("you Entered invalid value");

            }
        }
    }

    public static void createNewAccount() {
        Random rand = new Random();
        String accountID = String.format("IR-%010d",(long)(rand.nextDouble() * 10_000_000_000L));
        System.out.print("> Please enter your name: ");
        String name = sc.next();
        System.out.print("> please enter your password: ");
        String password = sc.next();
        System.out.print("> choose account type (1.saving - 2.checking) : ");
        int accTypeChoice = sc.nextInt();

        if(password.matches("\\d{4}")) {
            switch (accTypeChoice) {
                case 1:account = new Saving(name,password,accountID);break;
                case 2:account = new Checking(name,password,accountID);break;
                default:System.out.println("you Entered invalid value for account type");
            }
        }else{
            System.out.println("you Entered invalid value for password");
        }

    }
}
