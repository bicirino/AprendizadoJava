/* 

Modelos de grafos de transações entre clientes e estabelecimentos comerciais frequentemente são representados em matrizes de adjacência ou matrizes de risco N x M 

Nesta tarefa, o motor de detecção de anomalias precisa realizar uma varredura de perímetro, inspecionando exclusivamente a fronteira externa da matriz 
no sentido horário para avaliar os nós expostos na borda da rede.

📋 Descrição do Problema
    
    Dada uma matriz bidimensional de inteiros matrix com dimensões N x M (N linhas e M colunas),
    escreva um método que retorne todos os elementos da sua fronteira externa (perímetro) em ordem horária, iniciando no canto superior esquerdo (0, 0).

🔄 Ordem de Percurso Obrigatória:

    Linha do Topo: da esquerda para a direita (c = 0 ... M - 1 ).

    Coluna da Direita: de cima para baixo (r = 1 ... N - 1 ).

    Linha da Base: da direita para a esquerda (c = M-2 ... 0), apenas se houver mais de uma linha (N > 1).

    Coluna da Esquerda: de baixo para cima (r = N-2 ... 1), apenas se houver mais de uma coluna (M > 1).

⚠️ Atenção aos Cantos e Sobreposições: Nenhum elemento deve ser visitado ou duplicado mais de uma vez! 
    
    Cuidado especial com matrizes unidimensionais (1 x M ou N x 1) e matrizes unitárias (1 x 1).



*/

package Desafio04;

import java.util.Arrays;

public class MatrixScanner{ 

    public int[] solution (int matrix[][]){ 

        // Verificações de Edge Cases (casos de borda)
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0){ 

            // Retorna um array vazio para evitar NullPointerException 
            return new int[0];  
        }

        // Quantidade de linhas 
        int i = matrix.length;
        
        // Quantidade de colunas 
        int j = matrix[0].length; 
        
        // Quantidade de elementos na borda 
        int totalElements; 

        // Matriz com apenas uma linha 
        if (i == 1){ 

            // A borda é a própria linha inteira 
            totalElements = j; 
        } 
        
        // Matriz com apenas uma coluna 
        else if (j == 1) {

            // A borda é a própria coluna inteira 
            totalElements = i; 
        }
        else { 
            // Fórmula do Perimetro: 2 * topo/base + 2 * laterais (excluindo os 4 cantos compartilhados)
            totalElements = 2 * (i + j) - 4; 
        }

        // Vetor final onde guardaremos todos os elementos na ordem solicitada 
        int result[] = new int[totalElements]; 

        // Ponteiro de escrita: indica qual índice do vetor 'result' o próximo número será salvo  
        int idx = 0; 

        // Linha fixada em 0, as colunas 'c' variam de 0 até j - 1
        // Captura o canto superior esquerdo (0,0) e o canto superior direito (0, j - 1)
        for (int c = 0; c < j; c++){ 
            result[idx++] = matrix[0][c]; 
        }

        // Coluna fixa na última posição : (j - 1)
        // 'r' deve começar em 1 (e não em 0) pois a célula matrix[0][j - 1] já foi lida. Se começasse em 0, duplicaria o canto
        for (int r = 0; r < i; r++){ 
            result[idx++] = matrix[r][j - 1]; 
        }


        // Só executa se houver mais de uma linha 
        // Se i == 1, a base seria a mesma linha 0 já percorrida no Passo 4.
        if (i > 1){

            // Linha fixa na última posição: (i - 1).
            // Coluna 'c' começa em j - 2 até 0, incluindo o canto inferior esquerdo matrix[ i - 1][0]
            for (int c = j - 2; c >= 0; c--){ 
                result[idx++] = matrix[i - 1][c]; 
            }

         }

         // Só executa se houver mais de uma coluna 
         // Se j == 1, a coluna esquerda seria a mesma coluna 0 já percorrida.
         if (j > 1){

            // Coluna fixa na primeira posição: (0).
            // Linha 'r' começa em i - 2 até r > 0
            for (int r = i - 2; r > 0; r--){ 
                result[idx++] = matrix[r][0]; 
            }
          }
          
          // Retorna o array preenchido com todo o perímetro
          return result; 
    
    }

    // === TESTES LOCAIS (PARA CONFIRMAÇÃO) === 
    public static void main(String[] args){ 

        MatrixScanner scanner = new MatrixScanner(); 

        int m1[][] = { 
            {1 , 2 , 3}, 
            {4 , 5 , 6}, 
            {7 , 8 , 9}
        }; 
        System.out.println("Matriz 3x3: " + Arrays.toString(scanner.solution(m1)));

        int m2[][] = {{10, 20, 30, 40}};
        System.out.println("Linha única: " + Arrays.toString(scanner.solution(m2)));

        int[][] m3 = {{5}, {15}, {25}};
        System.out.println("Coluna única: " + Arrays.toString(scanner.solution(m3)));


    }

} 


