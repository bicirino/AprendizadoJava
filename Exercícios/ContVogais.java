import java.util.*; 

public class ContVogais {

    public static int contarVogais (String texto){ 

        if (texto == null){ 
            return 0; 
        }

        int contador = 0; 

        String textoMinusculo = texto.toLowerCase(); 

        for (int i = 0; i < textoMinusculo.length(); i++){ 

            char letra = textoMinusculo.charAt(i); 

            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u'){ 

                contador++; 

            }
        }

        return contador; 
    }

    public static void main(String[] args){

        Scanner scan = new Scanner (System.in);  

        System.out.print("Digite o texto: ");
        String texto = scan.nextLine(); 

        System.out.println("A palavra " + texto + "possui: " + contarVogais(texto) + " vogais"); 
        
    }
    
}
