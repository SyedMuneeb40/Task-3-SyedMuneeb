package com.project_3;

import java.util.Scanner;

public class Keypad {

    private String iban;
    private String password;
    private int ibanLength = 14;
    Scanner sc = new Scanner(System.in);
    String enterIban(){
        do{
            System.out.println("Enter Your IBAN Number (42101-xxxxxx-x) (Type ESC to go home screen)");
            iban = sc.next();
            if(iban.equalsIgnoreCase("ESC")){
                return "ESC";
            }
        }while(iban.length() != ibanLength || !iban.startsWith("42101"));
        return iban;
    }

    String enterPassword(){
            System.out.println("Enter Your Account PIN (Type ESC to go home screen)");
            password = sc.next();
            if(password.equalsIgnoreCase("ESC")){
                return "ESC";
            }
            return password;
    }



}
