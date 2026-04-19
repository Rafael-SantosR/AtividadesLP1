package org.example;

public class Cliente {
    public String nome;
    public String cpf;
    public int idade;

    public Cliente(String nome, String cpf, int idade) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
    }

    // Métodos para os botões de ação
    public String realizarCorte() { return "O cliente " + (nome.isEmpty() ? "padrão" : nome) + " realizou um corte degradê."; }
    public String fazerBarba() { return "O cliente solicitou o serviço de barba com toalha quente."; }
    public String pagar() { return "Pagamento processado com sucesso via PIX/Cartão."; }
}