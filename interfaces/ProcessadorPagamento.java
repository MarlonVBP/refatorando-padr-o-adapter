package src.interfaces;

// TARGET (ALVO)
// Esta é a interface que o nosso sistema novo espera utilizar.
public interface ProcessadorPagamento {
    
    // O sistema novo trabalha com Reais (double)
    void processarPagamento(double valorReais, String nomeCliente);
}