package Inputs;
import java.io.BufferedReader; // Importa a classe que armazena o texto em memória 
import java.io.InputStreamReader; // Importa a classe que lê os bytes do teclado e os converte em caracteres 
import java.io.IOException; // Importa a classe que trata exceções de entrada e saída (obrigatória para operações de I/O)



public class InputBuff  { 
    
    // O throws 'IOException' avisa ao Java que este método pode gerar um erro de leitura e que estamos cientes disso 
    public static void main(String[] args) throws IOException{ 


        // Criando o BufferedReader para ler a entrada do usuário 
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));  

        // Usamos o "print" (sem o "ln") para que o usuário digite a resposta na mesma linha da pergunta 
        // "ln" -> "line"
        System.out.print("Digite sua idade: "); 

        // Lendo a entrada do usuário como a variável "idade" do tipo string 
        String entrada = reader.readLine(); 

        // Convertendo a String de entrada para um número inteiro e armazenando na variável "idade" do tipo inteiro 
        int idade = Integer.parseInt(entrada); 

        // Estrutura condicional de checagem da idade do usuário para determinar se ele é maior ou menor de idade 
        if (idade >= 18){ 
            System.out.println("Você é maior de idade.");
        } else {
            System.out.println("Você é menor de idade.");
        } 

        // Fechando o BufferedReader (leitor de buffer) para liberar recursos do sistema 
        reader.close(); 

    } // Fim do método main (principal)

} // Fim da classe 