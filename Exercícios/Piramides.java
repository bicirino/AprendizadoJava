/*
Escreva um programa que peça ao usuário a altura de uma pirâmide (um número inteiro) e desenhe uma pirâmide de asteriscos (*) alinhada ao centro.

    Exemplo de entrada: 4

    Saída esperada:

    *
   ***
  *****
 *******
*/

import java.util.*; 

public class Piramides { 

    public static void main (String args[]){ 

        Scanner scan = new Scanner(System.in); 


        System.out.print("Enter the height of the pyramid: "); 
        int altura = scan.nextInt(); 

        // =======================================
        // LAÇO 1 (CONTROLADOR DE LINHAS )
        // =======================================
        // Este loop rodará uma vez para cada linha da pirâmide 
        // "i" representa a linha atual que estamos trabalhando 
        // Começa na linha 1 -> altura 

        for (int i = 1; i <= altura; i++) { 
            
            // =======================================
            // LAÇO 2 (IMPRIMIR ESPAÇOS)
            // =======================================
            // Para pirâmide ficar centralizada, precisamos "empurrar" ela para direita 
            // Quanto mais alta a linha, mais espaços à esqueda ela precisará 
            // Exemplo para altura 4:
            // - Na linha 1: precisamos de (4 - 1) = 3 espaços.
            // - Na linha 2: precisamos de (4 - 2) = 2 espaços.
            // - Na linha 3: precisamos de (4 - 3) = 1 espaço.
            // - Na linha 4: precisamos de (4 - 4) = 0 espaços.
            // Nisso, tiramos tipo uma fórmula para calcular número de espaços: Altura - posição do elemento (i)
            
            for (int e = 1; e <= (altura - i); e ++ ){ 
                System.out.print(" "); 
            }
            

            // =======================================
            // LAÇO 3 (IMPRIMIR ASTERÍSCOS)
            // =======================================
            // Uma pirâmide sempre tem um número ímpar de asteriscos por linha (1, 3, 5, 7...).
            // Fórmula para números ímpares: (2 * linha atual - 1)
            // Exemplo para altura 4:
            // - Na linha 1: precisamos de (2 * 1 - 1) = 1 asterisco.
            // - Na linha 2: precisamos de (2 * 2 - 1) = 3 asteriscos.
            // - Na linha 3: precisamos de (2 * 3 - 1) = 5 asteriscos.
            // - Na linha 4: precisamos de (2 * 4 - 1) = 7 asteriscos.
            
            for (int a = 1; a <= (2 * i - 1); a++){ 
                System.out.print("*"); 
            }

            // Depois que o Java imprimiu todos os espaços e todos os asteriscos da linha atual, nós pularemos para próxima linha 
            System.out.println(); 
        }

        scan.close(); 
    }
}