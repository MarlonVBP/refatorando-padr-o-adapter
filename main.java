package src;

import src.adaptador.AdaptadorPagamento;
import src.interfaces.ProcessadorPagamento;
import src.legado.SistemaPagamentoAntigo;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Simulador de Sistema de Pagamentos ---");

        // 1. Instanciamos o sistema antigo (o "Adaptado")
        SistemaPagamentoAntigo sistemaAntigo = new SistemaPagamentoAntigo();

        // 2. Instanciamos o nosso adaptador, passando o sistema antigo para ele
        // O adaptador deve se comportar como um "ProcessadorPagamento" (o "Alvo")
        ProcessadorPagamento processador = new AdaptadorPagamento(sistemaAntigo);

        // 3. O sistema novo tenta processar um pagamento de R$ 50,00
        // Observe que passamos um double (50.00), mas o sistema antigo espera centavos (5000)
        System.out.println("Cliente tentando pagar R$ 50.00...");
        
        try {
            processador.processarPagamento(50.00, "Joao");
            System.out.println("----------------------------------------");
            System.out.println("Sucesso! O adaptador funcionou corretamente.");
        } catch (Exception e) {
            System.err.println("Erro: O adaptador ainda não foi implementado corretamente.");
            e.printStackTrace();
        }
    }
}