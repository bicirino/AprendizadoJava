//   Nesse arquivo veremos um exemplo de criação de uma classe, um objeto e seus atributos 

/* 
    Classe --> Tipo mais amplo (Ex: Estudantes de Ciências da Computação)
    Objeto --> Entidade dentro da classe (Ex: Gabriel Martins Cirino)
    Atributos --> Características do objeto (Nome, idade, gênero, ...)
*/ 


public class Student { 

    public String name; 
    public int age; 
    public char gender; 


    /* 
        --- PUBLIC --- 
        O "public" serve para definir a exposição de manipulação de uma variável - se ela pode ser manipulada ou alterada fora da classe: você usa o PUBLIC 

        --- PRIVATE --- 
        Caso você queira deixar uma variável "encapsulada", você pode usar o PRIVATE. Que garante que a variável só será manipulada dentro da classe dela. 

        --- PROTECTED --- 
        Garante que a variável só poderá ser acessada de dentro do mesmo pacote ou de classes que herdam ela. 

        --- BOAS PRÁTICAS --- 
        Quando você deixa uma variável public, você perde o controle sobre ela. 
        Qualquer outra classe pode alterar o valor dessa variável para algo inválido ou inesperado, quebrando a lógica do seu sistema. Então tenha cuidado ao usar o public. 

        --- PADRÃO DE VARIÁVEIS --- 
        Quando você não define nenhum desses antes da variável, a variável fica com a exposição PADRÃO ou DEFAULT. 
        Que garante que a variável só poderá ser acessada por classes que estão dentro do mesmo pacote (package).

    */

    /* 
    
        Coesão (Cohesion) é um dos princípios fundamentais do bom design de software. Ela mede o quão focada e bem delimitada é uma classe. 

        Devemos sempre focar que uma classe tenha uma coesão alta. Uma classe que faz apenas sua tarefa é uma classe altamente coesa. 

        Uma classe que faz um monte de tarefa de maneira confusa, não é coesa. 

    */
}
