package Desafio03;

import java.util.*; 

public interface BankingSystem {

    boolean createAccount(String accountId, double initialBalance); 
    double getBalance (String accountId); 

    boolean transfer(String fromAccountId, String toAccountId, double amount); 
    List <String> getTransactionHistory(String accountId); 


    
}
