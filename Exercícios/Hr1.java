/* 
Read "N" lines of input from stdin until you reach the End of File (No more inputs). Print each input in a different and numered line. 
*/ 
import java.util.Scanner; 

public class Hr1 { 

    public static void main(String[] args){ 
        Scanner scan = new Scanner(System.in); 

        int line_number = 1; 

        while (scan.hasNext()){ 

            String line = scan.nextLine(); 

            System.out.println(line_number + " " + line); 

            line_number++; 
        }
        
        scan.close(); 
    }
}