package Matrizes;
public class MatrizesForEach { 
    public static void main(String[] args){ 

        // define uma matriz (array bidimensional) com 3 linhas 
        // O número de colunas não é definido, o que permite criar uma "matriz irregular" (jagged array)
        int array[][] = new int[3][]; 

        // declara e inicializa um vetor (array unidimensional) de inteiroes 
        int numbers[] = {1, 2, 3}; 

        // Em Java, você nunca usa colchetes [...] para envolver os valores do array, apenas chaves {...}.

        // define a primeira linha (linha 0) da matriz como um novo array de dois elementos (1 e 2);
        array[0] = new int[]{1,2}; 

        // atribui o vetor 'numbers' à segunda linha 
        // agora a linha 1 faz referência ao vetor {1, 2, 3}
        array[1] = numbers; 

        // Define a terceira linha (linha 2) com um novo array de 6 elementos 
        array[2] = new int[]{1, 2, 3, 4, 5, 6}; 

        // Cria uma segunda matriz ('array2') já inicializada diretamente com seus valores.
        // Note que ela tem a mesma estrutura da matriz 'array', mas foi criada de forma mais direta e simplificada.
        int array2[][] = { {1, 2}, {1, 2, 3 }, {1, 2, 3, 4, 5, 6}};


        for (int[] baseArray: array){ 
            System.out.println("________________\n"); 
            for (int num: baseArray){ 
                System.out.print(num + " "); 
            }
        }
         

    }
}