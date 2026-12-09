package Inputs;
import java.util.Scanner; // Importa a classe Scanner para ler a entrada do usuário 

public class InputScan { 

    public static void main(String[] args) { 

        Scanner scanner = new Scanner(System.in); // Cria um objeto Scanner para ler a entrada do usuário 

        System.out.print("Digite sua idade: "); 

        if (scanner.hasNextInt()) { // Se a entrada do Scanner for inteira 
        // pense no Scanner como um leitor de código de barras em um supermercado. Ele fica esperando passar um produto (um dado) para ler. 
        // hasNextInt significa "tem um próximo inteiro?" Esse método retornará True ou False 

            int idade = scanner.nextInt(); // Lê a entrada do usuário como um número inteiro 
            //nextInt() é o método que lê o próximo inteiro do Scanner. Ele só será executado se hasNextInt() retornar True, ou seja, se houver um próximo inteiro para ler. 

            if (idade >= 18) { // Estrutura condicional para verificar se o usuário é maior ou menor de idade 
                System.out.println("Você é maior de idade.");
            } else {
                System.out.println("Você é menor de idade.");
            }

             scanner.close(); // Fecha o Scanner para liberar recursos do sistema 

        }
    }

}