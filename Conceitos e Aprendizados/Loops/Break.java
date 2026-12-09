package Loops;
/*  
Criar um programa que simula a tentativa de abrir um cofre. 
O usuário pode tentar digitar a senha quantas vezes quiser (um loop infinito), mas o programa deve parar imediatamente se:

    1.) O usuário digitar a senha correta (nesse caso, o cofre abre).

    2.) O usuário digitar uma palavra de saída de emergência (como o número 0).

*/ 

import java.util.*; 
import java.util.concurrent.ThreadLocalRandom; 
import java.util.Arrays; 

public class Break { 

    public static void main(String[] args){ 
        

        Scanner scan = new Scanner (System.in); 

        int[] senhaSecreta = new int [4]; 
        
        for (int i = 0; i < 4; i++){ 
            senhaSecreta[i] = ThreadLocalRandom.current().nextInt(1, 10); 

        }

        System.out.println("Type 4 numbers to guess the code: ");
        System.out.println("\nType '0' to exit the program");


        int[] tentativaUsuario = new int[4]; 

        while (!Arrays.equals(senhaSecreta , tentativaUsuario)){ 

            for (int i = 0; i < 4; i++){ 
                System.out.println("\n" + senhaSecreta[i] + " " ); 
            }
            System.out.println(); 

            for (int i = 0; i < 4; i++){ 
                
                System.out.print("\n\tType the number" + (i + 1) + ": ");
                tentativaUsuario[i] = scan.nextInt(); 

                if (tentativaUsuario[i] == 0){ 
                    System.out.println("Exiting..."); 

                    scan.close(); 
                    break; 
                }
            }

            if (Arrays.equals(senhaSecreta , tentativaUsuario)) { 
                System.out.println("\n\tRight code!"); 
            } else { 
                System.out.println("\n\tWrong code!"); 
            }
        }
    
    
    scan.close(); 

    }
}