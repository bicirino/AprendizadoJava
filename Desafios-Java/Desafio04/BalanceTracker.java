/* 

Descrição

No Nubank, as transações financeiras são processadas sequencialmente para manter o histórico de saldo em tempo real (ledger).

Você receberá um saldo inicial initialBalance e um array de inteiros transactions, onde:

    Valores positivos representam depósitos ou recebimentos PIX.

    Valores negativos representam saques ou transferências efetuadas.

Escreva um método em Java que calcule e retorne o saldo final da conta após processar todas as transações válidas.

Regra de Negócio: 
    Transações de saque (valores negativos) devem ser rejeitadas e ignoradas se o seu processamento fizer o saldo da conta ficar menor que 0 
    (não é permitido cheque especial / saldo negativo). 
    
    Transações rejeitadas não alteram o saldo.

Assinatura do Método

class Solution {
    public int solution(int initialBalance, int[] transactions) {
        // Sua implementação aqui
    }
}




*/


package Desafio04;

public class BalanceTracker {

    public int solution (int initialBalance, int transactions[] ){ 

        if (initialBalance < 0){ 
            throw new IllegalArgumentException(); 
        }
        
        int balance = initialBalance; 

        for (int i = 0; i < transactions.length; i++) { 

            if (initialBalance + transactions[i] < 0 ){ 
                
                // Pula a transação inválida e vai direto para o próximo 'i'
                continue;  
            }

            balance += transactions[i]; 

        }


    return balance; 
        
    }
    
}
