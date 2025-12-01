# **🛠️ Atividade Prática \- Semana 3: Padrão Adapter**

Bem-vindo ao desafio prático da Semana 3\! Seu objetivo é aplicar o padrão **Adapter** para resolver um problema real de incompatibilidade de interfaces.

## **💼 O Cenário**

Você trabalha em uma startup financeira que possui um sistema moderno de processamento de pagamentos. Recentemente, sua empresa adquiriu um concorrente antigo ("LegacyPay") e precisa integrar o sistema de cobrança deles ao seu.

O problema é que as interfaces são incompatíveis:

1. **Seu Sistema Novo:** Espera processar pagamentos usando double (ex: 100.50) e um método chamado processarPagamento.  
2. **O Sistema Antigo:** Só aceita pagamentos em int (centavos) e o método se chama realizarTransacao.

Você não pode alterar o código do Sistema Antigo (é uma biblioteca fechada/dll/jar).

## **🚀 Sua Missão**

Você deve implementar a classe AdaptadorPagamento.java para que ela atue como uma ponte, permitindo que o SistemaNovo utilize o SistemaAntigo sem quebrar o código.

### **Passos:**

1. Analise a interface ProcessadorPagamento (O Alvo).  
2. Analise a classe SistemaPagamentoAntigo (O Adaptado).  
3. Implemente a classe AdaptadorPagamento:  
   * Ela deve implementar a interface ProcessadorPagamento.  
   * No construtor, ela deve receber uma instância de SistemaPagamentoAntigo.  
   * No método processarPagamento, ela deve converter o valor de double para int (Reais para Centavos) e chamar o método do sistema antigo.  
4. Execute a classe Main e verifique se o pagamento foi processado com sucesso.

## **📂 Estrutura do Projeto**

src/  
├── interfaces/  
│   └── ProcessadorPagamento.java   \<-- Interface do sistema novo (NÃO MEXER)  
├── legado/  
│   └── SistemaPagamentoAntigo.java \<-- Classe do sistema antigo (NÃO MEXER)  
├── adaptador/  
│   └── AdaptadorPagamento.java     \<-- SEU CÓDIGO VAI AQUI  
└── Main.java                       \<-- Classe principal para testar

## **🧪 Exemplo de Saída Esperada**

Se sua implementação estiver correta, ao rodar o Main, você verá:

\--- Iniciando Processamento \---  
O sistema antigo detectou uma transação.  
LOG ANTIGO: Pagamento de 5000 centavos processado com sucesso para o cliente: Joao  
\-------------------------------  
Sucesso\! O adaptador funcionou.

Boa sorte\!
