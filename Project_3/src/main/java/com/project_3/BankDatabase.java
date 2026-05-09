package com.project_3;

import java.util.HashMap;
import java.util.Map;

public class BankDatabase {
    private final String dbName = "HBL DATABASE INTEGRATED";
    private  Map<String,BankAccount> Accounts;

    private BankAccount account_1 = new BankAccount("42101-123456-7","google123",500000.00);
    private BankAccount account_2  = new BankAccount("42101-234567-8",  "apple456",    250000.00);
    private BankAccount account_3  = new BankAccount("42101-345678-9",  "microsoft789",750000.00);
    private BankAccount account_4  = new BankAccount("42101-456789-0",  "amazon321",   120000.00);
    private BankAccount account_5  = new BankAccount("42101-567890-1",  "meta654",     980000.00);
    private BankAccount account_6  = new BankAccount("42101-678901-2",  "tesla987",    430000.00);
    private BankAccount account_7  = new BankAccount("42101-789012-3",  "netflix111",  150000.00);
    private BankAccount account_8  = new BankAccount("42101-890123-4",  "oracle222",   670000.00);
    private BankAccount account_9  = new BankAccount("42101-901234-5",  "intel333",    890000.00);
    private BankAccount account_10 = new BankAccount("42101-112233-6",  "samsung444",  300000.00);
    private BankAccount account_11 = new BankAccount("42101-223344-7",  "spotify555",  760000.00);

   public BankDatabase(){
       Accounts = new HashMap<>();

       Accounts.put(account_1.getIBAN(),account_1);
       Accounts.put(account_2.getIBAN(),account_2);
       Accounts.put(account_3.getIBAN(),account_3);
       Accounts.put(account_4.getIBAN(),account_4);
       Accounts.put(account_5.getIBAN(),account_5);
       Accounts.put(account_6.getIBAN(),account_6);
       Accounts.put(account_7.getIBAN(),account_7);
       Accounts.put(account_8.getIBAN(),account_8);
       Accounts.put(account_9.getIBAN(),account_9);
       Accounts.put(account_10.getIBAN(),account_10);
       Accounts.put(account_11.getIBAN(),account_11);
   }

    public Map<String, BankAccount> getAccounts() {
        return Accounts;
    }
}
