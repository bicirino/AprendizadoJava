/* 

Using Regex, we can easily match or search for patterns in a text. Before searching for a pattern, we have to specify one using some well-defined syntax.

In this problem, you are given a pattern. You have to check whether the syntax of the given pattern is valid.

Note: In this problem, a regex is only valid if you can compile it using the Pattern.compile method.

Input Format

The first line of input contains an integer N, denoting the number of test cases. The next N lines contain a string of any printable characters representing the pattern of a regex.

Output Format

For each test case, print Valid if the syntax of the given pattern is correct. Otherwise, print Invalid. Do not print the quotes.

*/ 
import java.util.Scanner;
import java.util.regex.*;

public class Hr6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        // Lê a primeira linha da entrada que contém a quantidade total de casos de teste
        // Usamos o Integer.parseInt para ler a linha inteira como texto e converter para número,
        // evitando problemas de o Scanner "pular" linhas na leitura seguinte.
        int testCases = Integer.parseInt(scan.nextLine());
        
        // ==========================================
        // LAÇO DE REPETIÇÃO (CONTROLADOR DOS TESTES)
        // ==========================================
        // Este loop 'while' vai rodar uma vez para cada caso de teste.
        // Enquanto 'testCases' for maior que zero, o programa continua processando.
        while (testCases > 0) {
            
            // Lê a string que contém o padrão Regex que precisamos validar nesta rodada
            String pattern = scan.nextLine();
            
            // ==========================================
            // ESTRUTURA TRY-CATCH (TRATAMENTO DE ERROS)
            // ==========================================
            // Como tentar compilar um Regex inválido faz o Java disparar um erro
            // que trava o programa, nós usamos o 'try' (tentar) para testar a ação com segurança.
            try {
                
                // O método Pattern.compile tenta analisar a sintaxe da String 'pattern'.
                // Se o padrão for válido em Java, ele compila com sucesso e o fluxo segue para a linha seguinte.
                Pattern.compile(pattern);
                
                // Se chegou até aqui sem dar erro, significa que a Regex é válida!
                System.out.println("Valid");
                
            } catch (PatternSyntaxException e) {
                
                // Se o Pattern.compile falhar por causa de um erro de sintaxe (como parênteses sem fechar),
                // o Java dispara uma exceção 'PatternSyntaxException'.
                // O bloco 'catch' captura esse erro específico e impede o programa de crashar,
                // permitindo que mostremos a mensagem "Invalid".
                System.out.println("Invalid");
                
            }
            
            // ==========================================
            // CONTROLE DO LOOP (DECREMENTO)
            // ==========================================
            // MUITO IMPORTANTE: Diminuímos o valor de 'testCases' em 1 a cada rodada.
            // Se esquecermos essa linha, 'testCases' continuará sendo o valor inicial para sempre,
            // criando um loop infinito que travará o servidor de testes.
            testCases--;
        }
        
        // Fecha o Scanner para liberar os recursos do sistema operacional
        scan.close();
    }
}