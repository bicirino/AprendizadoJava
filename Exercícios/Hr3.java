/* 
Generate a sequence of "n" numbers for each query based on the values "a", "b" and "n"

Term 0: a + 2^0 * b 
Term 1: a + 2^0 + 2^1 * b 
Term 2: a + 2^0 * b + 2^1 * b + 2^2 * b 

*/ 

import java.util.*; 

class Hr3 { 

    public static void main (String[] args) { 

        Scanner scan = new Scanner(System.in); 

        // lemos o primeiro número, que indica quantas consultas serão feitas 
        int t = scan.nextInt(); 

        for (int i = 0; i < t; i++){ 
            // Lemos os três valores de entrada da consulta atual: a, b e n 
            int a = scan.nextInt(); 
            int b = scan.nextInt(); 
            int n = scan.nextInt(); 

            // Criamos uma variável para guardar o resultado do termo atual 
            // Ela começa valendo "a", que é a base fixa de todos os termos da série 
            int currentSum = a; 

            for (int j = 0; j < n; j++){ 
                /*
                (1 << j) é uma operação binária, ela desloca o bit 1 para esquerda "j" vezes
                Que é exatamente o mesmo que calcular 2^j 
                */
                currentSum += (1 << j) * b; 

                // Imprime o termo atual seguido de um espaço, sem pular nenhuma linha 
                System.out.print(currentSum + " "); 
            }


            System.out.println(); 
        }

        scan.close(); 
    }
    
}