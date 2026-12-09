/* 

Você deve encontrar dois índices [i, j] no array offers cuja soma seja igual ao target, retornando [i, j] em ordem crescente. 
A solução precisa rodar em tempo linear O(N) usando um HashMap<Integer, Integer>.

import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] solution(int[] offers, int target) {
        // Escreva sua lógica aqui e me envie o código do VS Code!
    }
}

*/


package Desafio04;

import java.util.*; 

public class CreditLimitOptimizer {
    
    public int[] solution(int offers[], int target){ 

        // Declara o HashMap de dois inteiros (Valor do elemento e índice)
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < offers.length; i++){ 

            // Se temos 'i', para descobrir o 'j' basta fazer a diferença com o target 
            int complemento = target - offers[i]; 


            // Verifica se a chave já foi guardada anteriormente. Ou seja, iremos analisar se já passamos por um número que é igual ao complemento 
            if (map.containsKey(complemento)){ 

                // Caso sim, ele tetorna um vetor de inteiroes com os dois índices 
                return new int[] { map.get(complemento) , i}; 
            }

            // Cada elemento, é adicionado ao Hash no formato de [valor , índice (i)] para ser guaradado para depois. 
            map.put(offers[i], i); 
        }

        // Cria e retorna um array vazio 
        return new int[] {}; 
    }
}
