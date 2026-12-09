package Matrizes;
 

public class Matrizes { 
    public static void main(String[] args){ 

        // --- MATRIZES (arrays multidimensionais) --- 
        // Matrizes são vetores de duas dimensões, ou seja, para acessar qualquer informação você precisa de dois índices: linha e coluna 

        /* 
                    Coluna 0        Coluna 1        Coluna 2 

        Linha 0      [0][0]          [0][1]         [0][2]
        
        Linha 1      [1][0]          [1][1]         [1][2]

        Linha 2      [2][0]          [2][1]         [2][2]
        
        */ 
        
        int days[][] = new int[2][3]; 

        days[0][0] = 31; 
        days[0][1] = 28; 
        days[0][2] = 31; 
        days[1][0] = 30; 
        days[1][1] = 31; 
        days[1][2] = 30; 
          
        
        // --- PRIMEIRA MANEIRA DE IMPRESSÃO (Usando FOR)
        for (int i = 0; i < days.length; i++ ){

            for (int j = 0; j < days[i].length; j++){ 

                System.out.println(days[i][j]); 

            }
        }
        
        System.out.println("\n_______________________________________\n"); 

        // --- SEGUNDA MANEIRA DE IMPRESSÃO (Usando FOR EACH) 
        for (int[] baseArray: days){ 
            
            // Segundo FOR EACH para navegar pelas colunas de acordo com as linhas base 
            for (int day: baseArray){ 
                System.out.println(day); 
            }
        } 

         

    }
}