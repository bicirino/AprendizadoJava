package Arrays;
import java.util.*; 

public class Arrays2 { 

    public static void main(String[] args){ 

        Scanner scan = new Scanner (System.in); 
        
        
        String names[] = new String[3]; 

        
        for (int i = 0; i < 3; i ++){ 
            names[i] = scan.next(); 

        }

        System.out.println("\n ____________________________ \n "); 
        
        
        // --- FOR EACH --- 
        // Serve para navegar pelo Array de maneira mais fácil 
        // Sintaxe: for (<TIPO> <ELEMENTO>: <ARRAY>)
        for (String name1 : names){ 
            
            System.out.println(name1); 
        }



        scan.close(); 

        
    }
}