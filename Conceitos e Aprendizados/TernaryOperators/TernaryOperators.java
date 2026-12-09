package TernaryOperators;
import java.util.*; 

public class TernaryOperators { 

    public static void main (String[] args){ 

        Scanner scan = new Scanner(System.in); 

        
        System.out.print("Type your current salary: "); 
        double salary = scan.nextDouble(); 

        String positiveMessage = "You are higher than Brazil's average"; 
        String negativeMessage = "You are below Brazil's average";

        /* 
            Operadores Ternários (?) são "atalhos" do laços de repetições tradicionais (if e else)

            Sintaxe: 
                <condição> ? <true> : <false>

        */ 

        String displayMessage = salary >= 3000 ? positiveMessage : negativeMessage; 


        System.out.println(displayMessage); 


        scan.close(); 
    }

}