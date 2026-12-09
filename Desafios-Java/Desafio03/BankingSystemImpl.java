package Desafio03;

import java.util.*;

public class BankingSystemImpl implements BankingSystem {

    private static class Account {
        String accountId; 
        double initialBalance; 

        Account(String accountId, double initialBalance){ 
            this.accountId = accountId; 
            this.initialBalance = initialBalance; 
        } 

    }

    private List<Account> accounts = new ArrayList<>(); 


    public boolean createAccount (String accountId, double initialBalance){ 

            if (accountId == null || accountId.equals("")){ 
                throw new IllegalArgumentException(); 
            }

            if (initialBalance < 0){ 
                throw new IllegalArgumentException(); 
            }

            for (Account a : accounts ){ 
                
                if (a.accountId.equals(accountId)){ 

                    return false; 
                }
            }

            accounts.add(new Account(accountId, initialBalance)); 

            return true; 
        }



        public double getBalance (String accountId){ 

            if (accountId == null || accountId.equals("")){ 
                
                return -1.0; 
            }

            for (Account a : accounts){ 
                
                if (a.accountId.equals(accountId)){ 
                    
                    return a.initialBalance; 
                }
            }

            return -1.0; 

        } 

}
