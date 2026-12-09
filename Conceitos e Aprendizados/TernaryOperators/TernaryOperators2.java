package TernaryOperators;
import java.util.*; 


public class TernaryOperators2 { 

    public static void main (String[] args){ 

        Scanner scan = new Scanner(System.in); 

        
        System.out.print("Type your age: "); 
        int age = scan.nextInt(); 

        String category; 

        category = age < 4 ? "You are too young to be included in a category" 
            : age >= 4 && age < 6 ? "You are 'Mighty Might'!" 
            : age >= 6 && age < 10 ? "You are 'Pee Wee'!"
            : age >= 10 && age < 13 ? "You are 'JUNIOR'!"
            : age >= 13 && age < 16 ? "You are 'Teen'!"
            : age >= 16 && age < 18 ? "You are 'JUVENILE'!" 
            : age >= 18 && age < 30 ? "You are 'ADULT'!" : "You are 'MASTER'!"; 

        System.out.println(category); 


        scan.close(); 
    }


}

