/* 
Create variables for the fields described below between <> and print the following message: 

I <name>, living at <address>, confirm that I received the salary of <salary> on <date>. 

*/ 

import java.util.Scanner; // Importa a classe Scanner para ler a entrada do usuário 
import java.time.LocalDate; // Importa a classe LocalDate para trabalhar com datas 


public class PrimitiveTypesExercise { // Inicia classe 

    // Inicia método principal (main)
    public static void main(String[] args) { 

        // Cria o objeto Scanner para ler a entrada do usuário 
        Scanner scanner = new Scanner(System.in); 

        
        System.out.print("Name: "); // Solicita ao usuário que insira seu nome, endereço e salário recebido
        String name = scanner.next(); // Lê o nome do usuário 

        System.out.print("Address: "); // Solicita ao usuário que insira seu endereço
        String address = scanner.next(); // Lê o endereço do usuário

        System.out.print("Salary received: "); // Solicita ao usuário que insira o salário recebido
        float salary = scanner.nextFloat(); // Lê o salário recebido do usuário

        LocalDate date = LocalDate.now(); // Obtém a data atual 

        System.out.println("I " + name + ", living at " + address + ", confirm that I received the salary of " + salary + " on " + date + ".");

        scanner.close(); // Fecha o objeto Scanner para liberar recursos 
    }
}