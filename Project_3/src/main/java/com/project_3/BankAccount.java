package com.project_3;

import java.util.Objects;

public class BankAccount {
    private String IBAN;
    private String Password;
    private Double balance;

    public BankAccount(String IBAN, String password , Double balance){
        this.IBAN = IBAN;
        this.Password = password;
        this.balance = balance;
    }

    public void deposit(Double amount){
        balance += amount;
    }

    public void withdraw(Double amount){
        balance -= amount;
    }

    public Double checkBalance(){
        return balance;
    }

    public String getIBAN() {
        return IBAN;
    }

    public String getPassword() {
        return Password;
    }

    public Double getBalance() {
        return balance;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return Objects.equals(IBAN, that.IBAN) && Objects.equals(Password, that.Password) && Objects.equals(balance, that.balance);
    }

    @Override
    public int hashCode() {
        return Objects.hash(IBAN, Password, balance);
    }


}
