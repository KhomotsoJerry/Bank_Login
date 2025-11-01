package org.khomotso;

import java.util.Scanner;

public class BankService {
    Account[] accounts = {
            new Account("Jerry","1234",500.00),
            new Account("khomotso","147",250.00)
    };
    public void start(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter username");
        String user = sc.nextLine();
        System.out.println("Enter password");
        String password = sc.nextLine();

        Account found = null;
        for (Account acc: accounts){
            if (acc.getUsername().equals(user) && acc.getPassword().equals(password)){
                found = acc;
                break;
            }
        }
        if (found != null){
            System.out.println("Successful Login");
            System.out.println("Balance: "+found.getBalance());
            System.out.println("Enter the amount you want to withdraw");
            double amount =sc.nextDouble();
            found.withdraw(amount);
        }else {
            System.out.println("Invalid credentials. Access denied");
        }
    }
}
