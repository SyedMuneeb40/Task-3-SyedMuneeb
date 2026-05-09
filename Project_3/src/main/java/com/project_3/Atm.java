package com.project_3;

import java.util.Scanner;

public class Atm {
    public static void main(String[] args){
        final BankDatabase bankDatabase = new BankDatabase();
        final CardReader cardReader = new CardReader(bankDatabase);
        final CashDispenser cashDispenser = new CashDispenser();
        final Keypad keypad = new Keypad();
        final Transaction transaction = new Transaction(bankDatabase, AtmController.getAtm_amount(),cardReader,cashDispenser);

        Scanner sc = new Scanner(System.in);
        int input ;
        String iban;
        String password;
        Double amount;

        do{
            System.out.println("Welcome to ATM");
            System.out.println("1)DEPOSIT");
            System.out.println("2)WITHDRAW");
            System.out.println("3)CHECK BALANCE");
            System.out.println("4)EXIT");
            System.out.println("Enter Your Choice:");
            input = sc.nextInt();
            sc.nextLine(); //clear buffer

            switch(input){
                case 1 :
                    System.out.println("############## Deposit Money ##############");
                    iban = keypad.enterIban();
                    if(iban.equalsIgnoreCase("ESC")){
                        break;
                    }
                    password = keypad.enterPassword();
                    if(password.equalsIgnoreCase("ESC")){
                        break;
                    }
                    System.out.println("Enter Amount To Deposit:");
                    amount = sc.nextDouble();
                    System.out.println(transaction.deposit(iban,password,amount));
                    break;
                case 2 :
                    System.out.println("############## Withdraw Money ##############");
                    iban = keypad.enterIban();
                    if(iban.equalsIgnoreCase("ESC")){
                        break;
                    }
                    password = keypad.enterPassword();
                    if(password.equalsIgnoreCase("ESC")){
                        break;
                    }
                    System.out.println("Enter Amount To Deposit:");
                    amount = sc.nextDouble();
                    System.out.println(transaction.withdraw(iban,password,amount));
                    break;
                case 3 :
                    System.out.println("############## CHECK BALANCE ##############");
                    iban = keypad.enterIban();
                    if(iban.equalsIgnoreCase("ESC")){
                        break;
                    }
                    password = keypad.enterPassword();
                    if(password.equalsIgnoreCase("ESC")){
                        break;
                    }
                    System.out.println(transaction.check_balance(iban,password));
                    break;
                case 4 :
                    break;
            }

        }while(input != 4);

        System.out.println("Thanks For Using ATM");


    }
}
