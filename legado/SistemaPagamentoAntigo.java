package src.legado;

// ADAPTEE (ADAPTADO)
// Esta é uma classe legada, antiga. Imagine que é uma biblioteca fechada
// que você não pode editar.
public class SistemaPagamentoAntigo {
    
    // O sistema antigo trabalha apenas com Centavos (int) e tem um nome de método diferente
    public void realizarTransacao(int valorCentavos, String usuarioId) {
        System.out.println(">>> [SISTEMA ANTIGO] Conectando ao mainframe...");
        System.out.println(">>> [SISTEMA ANTIGO] Autorizando transação...");
        System.out.println(">>> [SISTEMA ANTIGO] Pagamento de " + valorCentavos + " centavos aprovado para: " + usuarioId);
    }
}