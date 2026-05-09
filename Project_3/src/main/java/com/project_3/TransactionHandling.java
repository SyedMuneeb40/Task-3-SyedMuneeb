package com.project_3;

public interface TransactionHandling {
    boolean authenticatedUser(String Iban,String password);
    String deposit(String iban , String Password , Double Amount);
    String withdraw(String iban , String Password , Double Amount);
    String check_balance(String iban , String Password);

}
