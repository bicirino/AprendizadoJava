/* 
The idea of the program is to show for the user how long (in months) he need to work to buy a thing based on his monthly capital. 

The user will type the value of his salary and of the object that he want to buy 

Beside that the program need to preview that the user wont use 100% of the salary. So the program will ask how much the user can safe per month (in %)

*/ 
import java.util.*; 
import java.lang.Math; 

public class WorkTime { 

    public static void main (String[] args){ 

        Scanner scan = new Scanner (System.in); 


        System.out.print("Type your monthly capital (in dollars): $"); 
        double capital = scan.nextDouble(); 

        System.out.print("\nHow much (in '%') you can save of this capital? (e.g: 15): "); 
        double porcentage = scan.nextDouble(); 

        porcentage /= 100; 
        double amount = (capital * porcentage); 

        System.out.print("\nType the name of the object: "); 
        String object_name = scan.next(); 


        System.out.print("\nType the value (in dollars) of the object that you want to buy: "); 
        double object_value = scan.nextDouble(); 


        // Math.ceil é uma função da biblioteca 'Math' para arredondar valores para cima 
        // 'ceil' -> ceiling (teto) -> arredondar para o teto 
        int months = (int) Math.ceil((double) object_value / amount);

        double years = (months / 12); 

        System.out.println("\nYou need " + months + " months or " + years + " years to buy: " + object_name + "\n"); 

        scan.close(); 

    }

}