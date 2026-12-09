/* 

Sistemas antifraude do Nubank precisam detectar a menor sequência contígua de transações (subarray) cuja soma seja estritamente maior que um valor limite threshold.

Dado o array amounts e o threshold:
    Retorne o menor tamanho de subarray contíguo com soma > threshold.
    Se nenhuma sequência atingir a soma necessária, retorne 0.
    Desempenho esperado: O(N) de tempo usando a técnica de Janela Deslizante (Sliding Window / Two Pointers), pois amounts.length pode ter até 10^5 elementos!
    
    
Assinatura do Método:Javapackage Desafio04;

public class PatternDetector {
    public int solution(int[] amounts, int threshold) {
        // Sua lógica aqui
    }
}
Exemplo Rápido:
    amounts = [2, 3, 1, 2, 4, 3], threshold = 7 --> Retorno: 3 (Subarray [2, 4, 3] soma 9 > 7).

*/


package Desafio04;

public class PatternDetector {

    /* 
        Para esse desafio, utilizaremos a técnica da Janela Deslizante (Sliding Window) com dois ponteiros (left e right) 

        Essa técnica é ideal para resolver este problema em tempo linear O(N)

        Como todos os valores do array são positivos, a soma de qualquer janela tem comportamento monotônico:
            
            Mover o ponteiro right para a direita aumenta a soma.

            Mover o ponteiro left para a direita diminui a soma.


    */

    
    public int solution (int amounts[], int threshold){ 
        
        int minLen = Integer.MAX_VALUE; 
        long currentSum = 0; 
        int left = 0; 

        // O ponteiro 'right' expande a janela para a direita 
        for (int right = 0; right < amounts.length; right++){ 
            currentSum += amounts[right]; 

            // Enquanto a soma da janela for maior que o threshold 
            // Registramos o tamanho atual e tentamos encolher a janela pela esquerda 
            while (currentSum > threshold){ 
                int currentLen = right - left + 1; 
                minLen = Math.min(minLen, currentLen); 

                // Encolhe a janela retirando o elemento da esquerda 
                currentSum -= amounts[left]; 
                left++; 
            }

        }

        // Se minLen não mudou, significa que nenhum subarray atingiu a soma necessária 
        return minLen == Integer.MAX_VALUE ? 0 : minLen; 
        
    }
    
}
