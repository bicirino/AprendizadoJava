/* 
You will receive 3 different variables, an integer, a Double and a String. After you just need to print it each one in a line
*/ 

import java.util.Scanner;

public class Hr2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        
        int i = scan.nextInt();
        double d = scan.nextDouble(); 
        
        scan.nextLine(); 
        
        String s = scan.nextLine(); 

        

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);
        
        
        scan.close(); 
    }
}