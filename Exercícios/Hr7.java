import java.util.*; 
 

public class Hr7 { 

    // --- VARIÁVEIS ESTÁTICAS (STATIC VARIABLES) --- 
    // Elas são declaradas com a palavra-chave 'static'. São como variáveis para o programa todo, não apenas para o método MAIN 
    // Pertencem à classe que ela foi criada (Hr7), e não à uma instância (objeto)
    static int B; 
    static int H; 
    static boolean flag = true; 

    // -- BLOCO DE INICIALIZAÇÃO ESTÁTICO (STATIC INITIALIZATION BLOCK) --- 
    // Este bloco roda AUTOMATICAMENTE assim que a classe é carregada na memória, garantindo que a leitura dos dados aconteça antes do método MAIN executar 
    static { 
        Scanner scan = new Scanner (System.in); 
        B = scan.nextInt(); 
        H = scan.nextInt(); 

        scan.close();

        // Lógica de validação da validar flag
        if ( B <= 0 || H <= 0){ 
            flag = false; 
            System.out.println("java.lang.Exception: Breadth and height must be positive"); 
        }
    }

public static void main(String[] args){ 
        if (flag){ 
            int area = B * H; 
            
            System.out.println(area); 
        }
    }
}