class Funcionario { 

    String nome; 
    int idade; 
    double salario; 

    // Construtor Vazio: Permite criar o objeto sem passar os dados na hora
    public Funcionario() { 
    }

    public void imprimirDados() { 
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade); 
        System.out.println("Salário: R$" + this.salario);  
    }
}

public class DD01 {

    // Utiliza o VarArgs mas poderia utilizar Arrays normal 
    public static double calcularMediaSalario(Funcionario... funcionarios){ 

        if (funcionarios.length == 0){ 

            return 0; 
        }

        double somaSalarios = 0; 

        for (Funcionario funcionario : funcionarios){ 
            
            somaSalarios += funcionario.salario; 
        }

        return somaSalarios / funcionarios.length; 

    }

    public static void main(String[] args) { 

        
        Funcionario funcionario01 = new Funcionario();  
        
        
        funcionario01.nome = "Gabriel Martins Cirino"; 
        funcionario01.idade = 19; 
        funcionario01.salario = 1700; 
        
        funcionario01.imprimirDados(); 
        
        System.out.println("-------------------");

        Funcionario funcionario02 = new Funcionario(); 

        funcionario02.nome = "Matheus Barros"; 
        funcionario02.idade = 26; 
        funcionario02.salario = 6000; 

        funcionario02.imprimirDados(); 

        System.out.println("-------------------");

        double media = calcularMediaSalario(funcionario01, funcionario02);
        
        System.out.println("A média salarial da equipe é: R$" + media);

        
    }
}