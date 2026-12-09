

public class StudentTest01 { 
    public static void main(String[] args){ 

        // Não preciso usar o 'import' porque os arquivos estão na mesma pasta 
        // Crio o meu objeto de estudante 
        Student student = new Student(); 
        
        student.age = 19; 
        student.name = "Gabriel Martins Cirino"; 
        student.gender = 'M'; 

        System.out.println("Student");
        System.out.println(student.age); 
        System.out.println(student.name); 
        System.out.println(student.gender); 
    }
}