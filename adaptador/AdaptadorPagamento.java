package src.adaptador;

import src.interfaces.ProcessadorPagamento;
import src.legado.SistemaPagamentoAntigo;

// TODO: Implemente o Padrão Adapter aqui
// 1. Implemente a interface 'ProcessadorPagamento'
// 2. Crie um atributo para armazenar o 'SistemaPagamentoAntigo'
// 3. No construtor, receba a instância do sistema antigo
// 4. No método 'processarPagamento', converta os dados e chame o 'sistemaAntigo'

public class AdaptadorPagamento implements ProcessadorPagamento {

    // private SistemaPagamentoAntigo ...

    public AdaptadorPagamento(SistemaPagamentoAntigo sistemaAntigo) {
        // ...
    }

    @Override
    public void processarPagamento(double valorReais, String nomeCliente) {
        // Lógica de adaptação aqui:
        // O valor vem em Reais (ex: 10.50), mas o sistema antigo espera Centavos (ex: 1050).
        // Converta o valor e chame o método do sistema antigo.
        
        System.out.println("TODO: Implementar a lógica do Adapter");
    }
}