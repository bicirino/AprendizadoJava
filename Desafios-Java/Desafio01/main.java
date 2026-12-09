/* 

Você deve implementar um sistema backend para gerenciar contas de clientes e processar transações financeiras. 
O teste é dividido em 4 níveis progressivos. 

Cada nível adiciona novos requisitos que exigem que você reaproveite, encapsule e refatore o código criado anteriormente.

*/

/* 
Nível 1: Operações Básicas e Casos Extremos (Corner Cases)
Objetivo: Implementar a estrutura inicial de uma conta e operações fundamentais de saldo (Depósito e Saque), garantindo validações de segurança.

Requisitos:
    Criar uma classe ou módulo de conta que armazena o saldo atual (inicialmente 0.0 ou um valor passado na criação).


Implementar o método depositar(valor):
    Deve somar o valor ao saldo.
    Corner Case: Valores menores ou iguais a zero devem lançar um erro ou retornar um código de falha específico (ex: ValueError).

Implementar o método sacar(valor):
    Deve subtrair o valor do saldo se houver fundos suficientes.
    Corner Case 1: Tentativa de saque maior que o saldo disponível deve ser rejeitada.
    Corner Case 2: Valores de saque menores ou iguais a zero devem ser rejeitados.

Implementar o método obter_saldo() que retorna o saldo formatado com precisão decimal.


*/


/* 

Nível 2: Processamento de Dados e Categorização
Agora vamos evoluir a sua classe Conta. No CodeSignal, você vai manter o código que já escreveu no Nível 1 e adicionar novos recursos.

Contexto do Nível 2
A diretoria do banco quer que o sistema passe a registrar o histórico de transações para permitir consultas e relatórios por categoria de gasto.

Novas Tarefas do Nível 2:

Criar uma estrutura para a Transação:
    Crie uma classe (ou registro interno) Transacao para guardar os dados de cada operação. Ela deve conter:
    tipo: "DEPOSITO" ou "SAQUE" (String)
    valor: o valor transacionado (double)
    categoria: a categoria da operação (String, ex: "Alimentação", "Lazer", "Salário").

Atualizar os métodos do Nível 1:
    Atualize os métodos depositar e sacar para aceitarem a categoria como parâmetro.
    Requisito de Sobrecarga / Compatibilidade: Para garantir que os testes do Nível 1 não quebrem, mantenha também os métodos antigos depositar(valor) e sacar(valor). Se a categoria não for informada, ela deve ser assumida automaticamente como "Geral".
    Sempre que um depósito ou saque for bem-sucedido, adicione um novo registro à lista de histórico da conta.

Implementar o método obterExtrato():
    Retorna uma lista (List<Transacao> ou List<String>) contendo todas as transações realizadas na conta até o momento.
    
Implementar o método calcularGastosPorCategoria(String categoria):
    Deve percorrer o histórico de transações e somar o valor total de todos os saques pertencentes àquela categoria.
    Corner Case Importante: Se a categoria informada não existir no histórico ou não tiver saques associados a ela, o método deve retornar 0.0 (e não lançar erro/exceção).

Dica de Estrutura para começar:
Você pode usar ArrayList do pacote java.util.* para armazenar o histórico na classe Conta:

Java
import java.util.ArrayList;
import java.util.List;

// Exemplo de classe auxiliar para a transação
class Transacao {
    private String tipo;
    private double valor;
    private String categoria;

    public Transacao(String tipo, double valor, String categoria) {
        this.tipo = tipo;
        this.valor = valor;
        this.categoria = categoria;
    }

    // Getters se necessário...
}


*/

/* 

Nível 3: Recursos Avançados (Transferências e Limite Diário)
Neste nível, adicionamos operações entre múltiplos objetos e regras de validação acumulativas.

Contexto do Nível 3
    O banco precisa permitir envio de recursos entre clientes e criar uma regra de segurança para limitar as saídas diárias de dinheiro.

Tarefas do Nível 3:


Adicionar o atributo de Limite Diário:
    Adicione o atributo private double limiteDiarioSaida; na classe Conta.
    Atualize o construtor da Conta para aceitar esse limite ou forneça um valor padrão (ex: 1000.0).

Implementar a verificação de Limite Diário:
    Toda operação que retira dinheiro (saques e transferências enviadas) deve contabilizar no limite diário.
    Crie um controle do valor total já sacado/transferido no dia.
    Corner Case: Se uma nova tentativa de saque ou transferência fizer o total acumulado do dia ultrapassar o limiteDiarioSaida, a operação deve ser rejeitada com IllegalArgumentException e nenhuma alteração no saldo deve ser feita.

Implementar o método transferir(Conta contaDestino, double valor):
    Transfere o valor da conta atual (origem) para a contaDestino.
    Registra uma transação do tipo "TRANSFERENCIA_ENVIADA" na conta de origem e "TRANSFERENCIA_RECEBIDA" na conta de destino (categoria "Transferência" ou "Geral").
    Corner Case 1: A conta de origem deve validar se valor > 0 e se possui saldo suficiente.
    Corner Case 2 (Consistência Atômica): Se a transferência falhar na validação do limite diário ou saldo da conta de origem, nenhuma das duas contas pode ter seu saldo alterado.
    Corner Case 3: Tentar transferir para uma contaDestino nula (null) ou para a própria conta (this) deve lançar erro.

Dica para o Limite Diário
Você pode criar um atributo private double totalSaidasDia = 0.0; e um método auxiliar de validação:

private void validarLimiteDiario(double valor) {
    if (totalSaidasDia + valor > limiteDiarioSaida) {
        throw new IllegalArgumentException("Limite diário de saídas excedido!");
    }
}

*/


/* 
Nível 4: Relatórios, Filtros e Consolidado da Conta
Objetivo: Implementar métodos de análise de dados e fechamento do histórico da conta para gerar relatórios consolidados para o cliente e 
para o banco.

Contexto do Nível 4
A diretoria precisa de recursos de auditoria e relatórios avançados. O sistema deve permitir buscar transações específicas por período/tipo e 
gerar um resumo financeiro geral da conta.

Novas Tarefas do Nível 4:

Implementar o método obterExtratoPorTipo(String tipo):
    Recebe um tipo de transação (ex: "DEPOSITO", "SAQUE", "TRANSFERENCIA_ENVIADA", "TRANSFERENCIA_RECEBIDA").
    Retorna uma List<Transacao> contendo apenas as transações correspondentes a esse tipo.
    Corner Case: Se o tipo for null, vazio ou não existir no histórico, deve retornar uma lista vazia (nunca null e sem lançar exceção).

Implementar o método gerarResumoFinanceiro():
    Retorna um objeto do tipo Map<String, Double> (ou ResumoFinanceiro se preferir) contendo o balanço consolidado da conta até o momento.
    
    O mapa deve conter exatamente as seguintes chaves (keys):
        "totalDepositado": Soma de todos os depósitos + transferências recebidas.
        "totalRetirado": Soma de todos os saques + transferências enviadas.
        "saldoAtual": O saldo corrente da conta.
        Corner Case: Se não houver transações, os totais depositados e retirados devem ser 0.0.

Implementar o método resetarLimiteDiario():
    O banco precisa de uma rotina de virada de dia que zere o acumulador totalSaidaDiaria para permitir novos saques/transferências no dia seguinte.
    
    O método deve zerar a variável totalSaidaDiaria (totalSaidaDiaria = 0.0;).

Dica para o Map<String, Double> em Java:
Você pode importar java.util.Map e java.util.HashMap e montar o retorno assim:


public Map<String, Double> gerarResumoFinanceiro() {
    Map<String, Double> resumo = new HashMap<>();
    
    // Faça os cálculos percorrendo o histórico...
    
    resumo.put("totalDepositado", totalDepositado);
    resumo.put("totalRetirado", totalRetirado);
    resumo.put("saldoAtual", this.saldo);
    
    return resumo;
}

*/


import java.util.*; 

class Conta { 
   private String nome_cliente; 
   private String senha_cliente; 
   private double saldo;  
   private double limiteDiarioSaida; 
   private double totalSaidaDiaria = 0.0; 

   private List<Transacao> historico = new ArrayList<>();  

    // Bloco opcional para inicialização do CodeSignal 
   public Conta(String nome_cliente, String senha_cliente, double saldo, double limiteDiarioSaida){ 
        this.nome_cliente = nome_cliente; 
        this.senha_cliente = senha_cliente; 
        this.saldo = saldo; 
        this.limiteDiarioSaida = limiteDiarioSaida; 
   }

   // Construtor adicional 
   public Conta(String nome_cliente, String senha_cliente, double saldo) {
        this(nome_cliente, senha_cliente, saldo, 1000.0);
    }

   
   private void validarLimiteDiario(double valor){ 
        if (totalSaidaDiaria + valor > limiteDiarioSaida){ 
            throw new IllegalArgumentException("Limite diário de operações esgotado!"); 
        }
            
    }

     
   public double depositar(double valor){ 
        return depositar(valor, "Geral"); 
   }

   
   public double depositar ( double valor, String categoriaOperacao){ 

        if (categoriaOperacao == null){ 
            categoriaOperacao = "Geral"; 
        }
    
       if (valor <= 0){ 
            throw new IllegalArgumentException("O valor armazenado deve ser maior que zero!"); 
       }

       saldo += valor; 

       historico.add(new Transacao("DEPOSITO", valor, categoriaOperacao)); 
       return saldo; 
        
        
    } 
    
    public double sacar (double valor){ 
        return sacar (valor, "Geral"); 
    }


    public double sacar (double valor, String categoriaOperacao){ 

        if (categoriaOperacao == null){ 
            categoriaOperacao = "Geral"; 
        }
        
        if (valor <= 0){ 
            throw new IllegalArgumentException("O valor a ser sacado deve ser maior do que zero!"); 
        }

        if (valor > saldo) {
            throw new IllegalArgumentException("O valor a ser sacado é maior que seu saldo!");
        }

        validarLimiteDiario(valor); 
        
        saldo -= valor; 

        totalSaidaDiaria += valor; 

        historico.add(new Transacao("SAQUE", valor, categoriaOperacao)); 

        

        return saldo; 
    } 

    public void transferir (Conta contaDestino, double valor){ 
        
        if (contaDestino == null){ 
            throw new IllegalArgumentException("Conta de destino inválida!"); 
        }

        if (contaDestino == this){ 
            throw new IllegalArgumentException("Não é possível transferir para própria conta!"); 
        }

        if (valor <= 0){ 
            throw new IllegalArgumentException("Não é possível transferir um valor menor ou igual a zero!"); 
        }

        if (valor > saldo){ 
            throw new IllegalArgumentException("Saldo insuficiente!"); 
        }

        validarLimiteDiario(valor);
        
        this.saldo -= valor; 
        this.totalSaidaDiaria += valor; 
        this.historico.add(new Transacao ("TRANSFERENCIA_ENVIADA" , valor, "Transferência")); 


        contaDestino.saldo += valor; 
        contaDestino.historico.add(new Transacao ("TRANSFERENCIA_RECEBIDA", valor, "Transferência")); 


    }
    
    public double obter_saldo(){
        return saldo; 
        
    } 

    public List<Transacao> obterExtrato() { 
        return historico; 
    }

    public double calcularGastosPorCategoria(String categoriaBuscada){ 
        double totalGastos = 0.0; 

        for (Transacao t: historico){ 
            if (t.getTipo().equals("SAQUE") && t.getCategoria().equalsIgnoreCase(categoriaBuscada)){ 
                totalGastos += t.getValor(); 
            }
        }

        return totalGastos; 

    }

    public List<Transacao> obterExtratoPorTipo(String tipoTransacao){ 
        List<Transacao> resultado = new ArrayList<>(); 

        if (tipoTransacao == null){ 
            return resultado; 
        }

        for (Transacao t : historico){ 
            if(t.getTipo().equalsIgnoreCase(tipoTransacao)){ 
                resultado.add(t); 
            }
        }

        return resultado; 
    }

    public Map<String , Double> gerarResumoFinanceiro(){ 
        double totalDepositado = 0.0; 
        double totalRetirado = 0.0; 

        for (Transacao t : historico ){ 
            String tipo = t.getTipo(); 

            if (tipo.equals("DEPOSITO") || tipo.equals("TRANSFERENCIA_RECEBIDA")){ 
                totalDepositado += t.getValor(); 
            }
            else if (tipo.equals("SAQUE") || tipo.equals("TRANSFERENCIA_ENVIADA")){ 
                totalRetirado += t.getValor(); 
            }
        }

        Map<String, Double> resumo = new HashMap<>(); 
        resumo.put("totalDepositado" , totalDepositado); 
        resumo.put("totalRetirado", totalRetirado); 
        resumo.put("saldoAtual", this.saldo); 

        return resumo; 
    }

    public void resetarLimiteDiario(){ 
        this.totalSaidaDiaria = 0.0; 
    }

    
} 

class Transacao { 
    private String tipoTransacao; 
    private double valorTransacao; 
    private String categoriaOperacao; 


    public Transacao (String tipoTransacao, double valorTransacao, String categoriaOperacao){ 
        this.tipoTransacao = tipoTransacao; 
        this.valorTransacao = valorTransacao; 
        this.categoriaOperacao = categoriaOperacao; 
    }

    public String getTipo(){ 
        return tipoTransacao; 
    }

    public double getValor(){ 
        return valorTransacao; 
    }

    public String getCategoria(){ 
        return categoriaOperacao; 
    }

    

}