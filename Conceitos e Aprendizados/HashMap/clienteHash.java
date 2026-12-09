/* 

    --- HASHMAP (TABELA HASH) --- 

    HashMap (tabela hash) é uma estrutura de dados usada para armazenar informações no formato chave-valor, permitindo buscar, inserir 
    e remover dados de forma extremamanente rápida. 

    Em vez de procurar um elemento percorrendo uma lista item por item (o que pode ser lento), o HashMap usa uma função matemática (função hash) que converte 
    a chave diretamente no endereço de memória onde o valor está guardado. 

    Exemplo da estrutura em funcionamento: 
        Chave (Key)         Valor (Value)

        "cpf_123"           Maria Silva, 29 anos
        "cpf_456"           João Souza, 35 anos
        "cpf_789"           Ana Costa, 42 anos


    Em java, é sempre necessário importar a classe java.util.HashMap e definir os tipos da Chave e do Valor durante a declaração do HashMap. 

*/

package HashMap;

import java.util.HashMap; 

public class clienteHash {

    public static void main(String[] args){ 

        HashMap <String, String> usuario = new HashMap<>(); 

        usuario.put("cpf" , "123.456.789-10"); 
        usuario.put("nome" , "Gabriel Cirino"); 

        String nome = usuario.get("nome"); 
        boolean existe = usuario.containsKey("cpf"); 

        usuario.remove("cpf"); 


    }
    
}
