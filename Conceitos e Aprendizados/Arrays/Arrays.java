public class Arrays { 
    public static void main(String[] args){ 

        
        int pessoas[] = null;  // Não pode ser definida como zero porque zero é um número e seria contado como um número do array [NÃO SE PODE FAZER ISSO COM VARIÁVEIS NORMAIS]

        int idades[] = new int[3]; // <Tipo> <Nome>[] = new <tipo>[tamanho]
        /* 
        Por que usamos NEW para criar um vetor? 
            Em java, vetores são tratados como objetos (tratados de maneira diferente das variáveis, em uma memória diferente) 

            E o NEW serve justamente para dizer ao java: "Ei! Esse é um objeto, guarde ele numa memória diferente"
        */

       idades[0] = 12; 
       idades[1] = 33; 
       idades[2] = 47; 

       System.out.println(idades[2]); 





    }
}