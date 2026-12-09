/* 
Desafio: O Controlador de Peso do Elevador de Carga

Objetivo: Você precisa programar o software de segurança de um elevador de carga industrial. O elevador tem um limite máximo de peso de 1000 kg que podem ser dividas em N caixas.

    O usuário vai digitando o peso de cada caixa que ele coloca no elevador, uma por uma. O programa deve parar imediatamente (usando o break) se:

    O usuário digitar 0 (indica que ele terminou de carregar antes de atingir os limites).

    O peso total acumulado passar de 1000 kg (o elevador entra em alerta de sobrecarga).

*/ 

import java.util.*; 

public class PesoElevador { 
    
    public static void main(String[] args){ 

        Scanner scan = new Scanner(System.in); 

        System.out.println("------ Charge controler - Elevator ------"); 


        

        System.out.print("Type the number of boxes: "); 
        int number_boxes = scan.nextInt(); 

        
        if (number_boxes > 7){ 
            System.out.print("Are you sure? " + number_boxes + " boxes may be a lot! (y / n): "); 
            char Answer = scan.next().charAt(0); 
            
            if (Answer == 'y'){ 
                System.out.println("Continuing..."); 
            } 
            
            else { 
                System.out.println("Ok! Type the new number of boxes: "); 
                number_boxes = scan.nextInt(); 
            }
        
        }

        double boxes[] = new double[number_boxes]; 

        double sum = 0;

        for (int i = 0; i < number_boxes; i++){ 
            System.out.print("Type the weight (kg) of the box number " + i + ":"); 
            boxes[i] = scan.nextDouble(); 

            sum += boxes[i]; 

            if (sum > 1000){ 
                System.out.println("The max weight is 1000kg!"); 
                break; 
            } else { 
                continue; 
            }
        }

        if (sum > 1000){ 
            System.out.println("The total of boxes are too heavy! Use in maximum 1000kg"); 
        } else { 
            System.out.println("You have " + sum + "kg in total - You can use the elevator!" );
        }

        
     scan.close(); 

    }
}