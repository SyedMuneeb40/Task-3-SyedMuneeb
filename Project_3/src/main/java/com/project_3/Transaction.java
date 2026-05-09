package com.project_3;


public class Transaction implements TransactionHandling{
    private BankDatabase bankDatabase;
    private Double atmBalance;
    private CardReader cardReader;
    private CashDispenser cashDispenser;

    public Transaction(BankDatabase bankDatabase , Double atmBalance , CardReader cardReader , CashDispenser cashDispenser){
        this.bankDatabase = bankDatabase;
        this.atmBalance = atmBalance;
        this.cardReader = cardReader;
        this.cashDispenser = cashDispenser;
    }

    @Override
    public boolean authenticatedUser(String Iban, String password) {
        if(cardReader.find_account(Iban).equalsIgnoreCase("FOUND")){
            BankAccount account = bankDatabase.getAccounts().get(Iban);
            return account.getPassword().equalsIgnoreCase(password);
        }
        return false;
    }

    @Override
    public String deposit(String iban, String Password, Double Amount) {
        if(authenticatedUser(iban , Password)){
            BankAccount account = bankDatabase.getAccounts().get(iban);
            account.deposit(Amount);
            return "Successfully Amount has been Deposited In you Account ISBN:"+ iban;
        }
        return "ACCOUNT/PASSWORD INCORRECT";
    }

    @Override
    public String withdraw(String iban, String Password, Double Amount) {
        if(authenticatedUser(iban , Password)){
            BankAccount account = bankDatabase.getAccounts().get(iban);
            if(account.getBalance() >= Amount && atmBalance >= Amount) {
                account.withdraw(Amount);
                System.out.println(cashDispenser.dispense_money(Amount));
                return "Successfully Amount has been Withdraw From your Account ISBN:"+ iban;
            }else{
                return "Insufficient Balance In Your Account IBAN"+ iban;
            }
        }
        return "ACCOUNT/PASSWORD INCORRECT";
    }

    @Override
    public String check_balance(String iban, String Password) {
        if(authenticatedUser(iban , Password)){
            BankAccount account = bankDatabase.getAccounts().get(iban);
            return "Balance Of Your Account("+iban+") Is "+  account.checkBalance();
        }
        return "ACCOUNT/PASSWORD INCORRECT";
    }
}
