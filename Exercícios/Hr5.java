import java.util.*; 


public class Hr5 { 

    public static void main (String[] args){ 


        

        try { 

            Scanner scan = new Scanner (System.in); 
            
            // Lê o número inteiro que será convertido a String 
            int n = scan.nextInt(); 

            // Fecha o Scanner porque não iremos mais precisar dele, assim liberamos memória do sistema 
            scan.close(); 


            // Converte o valor inteiro de "n" em uma String "s", usando "valueOf(valor)"
            String s = String.valueOf(n); 


            // Laço de repetição que verifica se a conversão foi feita corretamente 
            // Ele pega a String 's' modificada, transforma em inteiro novamente e compara com valor de "n"

            /* 
            
               [n]  (int/Número)
                |
                |   String.valueOf(n)      <-- Transforma número em texto
                v
              ["n"]   (String/Texto)
                |
                |   Integer.parseInt("100")  <-- Transforma texto em número
                v
               [n]  (String/Texto)
            
            */ 

            if (n == Integer.parseInt(s)){ 
                System.out.println("Good Job"); 
            } else { 
                System.out.println("Wrong"); 
            }


        } catch (Exception e){ 
            System.out.println("Unsuccessful Termination!!");
        }
    }
}