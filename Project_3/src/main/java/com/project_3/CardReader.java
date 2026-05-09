package com.project_3;

public class CardReader {
    private BankDatabase bankDatabase;
    public CardReader(BankDatabase bankDatabase){
        this.bankDatabase = bankDatabase;
    }

    public String find_account(String iban){
        if(!bankDatabase.getAccounts().containsKey(iban)){
            return "NOT_FOUND";
        }
        return "FOUND";
    }

}
