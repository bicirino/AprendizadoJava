package Loops;
public class Loops { 

     public static void main (String[] args){ 
        // Nós temos três tipos de loops: While | Do-While | For 


        System.out.println("\t Using WHILE "); 

        int counter = 0; 
        while(counter < 10 ) { 
            System.out.println(++counter); 
        }


        System.out.println("\n -------------------------------------------------\n"); 


        System.out.println("\t Using DO WHILE "); 
        
        int counter2 = 10; 
        do { 
            System.out.println(counter2);
            counter2--; 


        } while (counter2 != 0); 

        System.out.println("\n -------------------------------------------------\n"); 


        System.out.println("\t Using FOR \n"); 

        for (int counter3 = 0; counter3 <= 50; counter3++){ 
            System.out.print(counter3 + "|"); 
        }

    }
}