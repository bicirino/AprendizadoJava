import java.util.*; 

public class StudentTest02 { 
    public static void main(String[] args){ 


        Scanner scan = new Scanner(System.in); 

        // Uso a classe (Student) já criada e atribuo a variável de referência "student"
        Student student = new Student(); 

        // Atribuo a mesma classe a uma outra variável 
        Student student2 = new Student(); 

        // --- Obtendo valores para nova variável --- 
        System.out.print("Student name: "); 
        student2.name = scan.nextLine(); 

        System.out.print("Student gender: "); 
        student2.gender = scan.next().charAt(0); 

        System.out.print("Studente age: "); 
        student2.age = scan.nextInt(); 

        scan.close(); 

        //-------------------------------------------

        System.out.println("--- DEFAULT VALUES --- "); 
        System.out.println(student.age); 
        System.out.println(student.gender); 
        System.out.println(student.name); 

        System.out.println(); 
        
        System.out.println("--- NEW VALUES --- "); 
        System.out.println(student2.age); 
        System.out.println(student2.gender); 
        System.out.println(student2.name); 

    }
}