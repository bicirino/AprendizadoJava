/*
Enunciado: Dado um array de inteiros, crie um método contem Duplicados(int[] nums) que retorne true se qualquer valor aparecer pelo menos duas vezes no array, 
e false se todos os elementos forem distintos. 

O seu algoritmo deve rodar em complexidade de tempo linear: O(n).

Exemplo de Entrada: [1, 2, 3, 1] -> Retorna true
Exemplo de Entrada: [1, 2, 3, 4] ->  Retorna false


Dica de Implementação: Ao iterar pelo array, tente adicionar cada número em um HashSet (que não permite elementos duplicados). 
O método .add() do HashSet retorna false se o elemento já existir no conjunto, o que indica uma duplicata instantaneamente.


*/  

import java.util.Scanner;

public class AnaliseDeDuplicatas {
    public static void main(String[] args) {
        // Cria o Scanner para ler a entrada do teclado
        Scanner scan = new Scanner(System.in);
        
        // Cria o array para armazenar os 4 números
        int[] valores = new int[4];

        System.out.println("Type 4 numbers:");
        
        // Loop para ler os números e salvar no array
        for (int i = 0; i < 4; i++) {
            valores[i] = scan.nextInt();
        }

        // Variável para guardar o resultado (começa como false)
        boolean temDuplicado = false;

        /*
         * ANALISANDO ELEMENTO POR ELEMENTO:
         * O primeiro loop (i) escolhe o número atual a ser comparado.
         * Ele vai até a penúltima posição (valores.length - 1).
         */
        for (int i = 0; i < valores.length - 1; i++) {
            
            /*
             * O segundo loop (j) começa sempre uma posição à frente de 'i' (j = i + 1).
             * Isso evita comparar o número com ele mesmo e compara apenas com os próximos.
             */
            for (int j = i + 1; j < valores.length; j++) {
                
                // Se encontrar dois valores iguais nas posições 'i' e 'j'
                if (valores[i] == valores[j]) {
                    temDuplicado = true; // Achamos um duplicado!
                    break;               // Para o loop interno, pois já achou
                }
            }
            
            // Se já achou um duplicado, não precisa continuar o loop externo também
            if (temDuplicado == true) {
                break;
            }
        }

        // Exibe o resultado na tela
        System.out.println(temDuplicado);
        
        // Fecha o scanner
        scan.close();
    }
}