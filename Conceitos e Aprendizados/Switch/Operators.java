package Switch;
import java.util.Scanner; 

public class Operators { 

    public static void main(String[] args) { 

        Scanner scanner = new Scanner(System.in); 
        int operation; 

        // Soma: "+" 
        // Subtração: "-"
        // Multiplicação: "*"
        // Divisão: "/"
        // Resto da divisão: "%"
        // Incremento: "++"
        // Decremento: "--"
        // Operadores de atribuição: "=", "+=", "-=", "*=", "/=", "%="
        // Operadores de comparação: "==", "!=", ">", "<", ">=", "<="

        do {  
        System.out.println("\n ----- Choose two numbers -----");

        System.out.print("-> First Number: "); 
        float number1 = scanner.nextFloat(); 

        System.out.print("-> Second Number: "); 
        float number2 = scanner.nextFloat();

        System.out.println("\n ----- Choose an operation -----");
        System.out.println("1 - Addition (+)");
        System.out.println("2 - Subtraction (-)");
        System.out.println("3 - Multiplication (*)");
        System.out.println("4 - Division (/)");
        System.out.println("5 - Remainder (%)");
        System.out.println("0 - Exit"); 
        
        System.out.print("-> "); 
        operation = scanner.nextInt(); 
        

        float result = 0; 

        switch (operation){ 
            
            case 0: 

                System.out.println("leaving..."); 

                break; 



            case 1: 
                result = number1 + number2; 
                System.out.println("\nResult: " + result); 
                
                break;

            case 2: 
                result = number1 - number2; 
                System.out.println("\nResult: " + result); 

                break; 

            case 3:
                result = number1 * number2; 
                System.out.println("\nResult: " + result); 

                break; 
            
            case 4: 
                result = number1 / number2; 
                System.out.println("\nResult: " + result); 

                break; 

            case 5: 

                result = number1 % number2; 
                System.out.println("\nResult: " + result ); 

                break; 
            
            default: 
                System.out.println("Operation not indentified! Try again"); 

                break; 

    }
        }while (operation != 0); 
 
        

        scanner.close(); 
    }
}