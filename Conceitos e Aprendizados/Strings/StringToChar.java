package Strings;
public class StringToChar {

    // Esse arquivo apenas ensinará a converter uma string para um array de caracteres 

    public static void main(String[] args){ 

        String texto = "JAVA"; 

        char letras[] = texto.toCharArray(); 

        for (int i =0; i < texto.length(); i++){ 
            System.out.println(letras[i]); 
        }
    
    }

} 