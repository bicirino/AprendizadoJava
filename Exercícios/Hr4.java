/* 
For each "n" inputs, we will determine if the primitives are capable of storing it. 

Example 

[Input]: 
5
-150
150000
150000000

[Output]: 
-150 can be fitted in:
* short
* int
* long
150000 can be fitted in:
* int
* long
1500000000 can be fitted in:
* int
* long


*/ 
import java.util.*; 

public class Hr4 { 

    public static void main(String[] args){ 

        // Criamos o scanner 
        Scanner scan = new Scanner(System.in); 

        // Lê o primeiro número inteiro que indica a quantidade de números a serem analisados 
        int n = scan.nextInt(); 

        // Loop que vai rodar "n" vezes, uma para cada número que o usuário digitar 
        for (int i = 0; i < n; i++){ 
            
            // O "try" serve para evitar que o programa quebre quando acontece um erro ou quando a ação é concluída 
            // É como você dizer ao Java: "Tente executar esse bloco de código, se tudo der certo, ótimo! Senão, vamos usar o Exception"
            try{ 

                
                // Recebe o número que o usuário deseja ler, usa o long para "garantir" que a entrada não falhará 
                long x = scan.nextLong(); 

                // Se a leitura deu certo, imprime a mensagem inicial obrigatória
                System.out.println(x + " can be fitted in:"); 

                /*
                Por que usaremos apenas apenas o "if", sem "else if"? 

                O else if funciona como estrutura de exclusão. Assim que o Java encontra uma condição verdadeira, ele executa o bloco correspondente e ignora os outros
                Se usássemos o else if, a saída seria: 
                "
                5 can be fitted in: 
                * byte 
                "

                Usar apenas o if garante que todos "se's" serão testados 

                */  


                if (x >= -128 && x <= 127){ 
                    System.out.println("* byte");
                }

                if (x >= -32768 && x <= 32767) { 
                    System.out.println("* short"); 
                }

                if (x >= -2147483648L && x <= 2147483647L) { 
                    System.out.println("* int");
                }
                
                // Se o código chegou até aqui sem estourar o 'try', significa que o número com certeza cabe em um 'long'. Portanto, imprimimos sempre.
                System.out.println("* long");

            // Tratamento de exceção 
            } catch (Exception e){  
                // O "e" depois do Exception é uma variável como qualquer outra e "Exception" é o tipo dela. Essa variável que irá guardar os detalhes desse erro 
                System.out.println(scan.next() + " cant be fitted anywhere."); 
            }
        }

    scan.close(); 
    }

}