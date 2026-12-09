package Loops;
public class Continue { 

    public static void main(String[] args){ 

        for (int i = 0; i <= 100; i++){ 

            if (i % 2 == 1 ){ 
                continue; // pula os números ímpares 
            }

            System.out.println(i); 
        }

    }
}