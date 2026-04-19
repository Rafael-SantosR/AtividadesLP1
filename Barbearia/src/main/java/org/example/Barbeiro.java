package org.example;

public class Barbeiro {
    private String nome;
    private String especialidade; // Troquei boolean por String para bater com o seu FXML anterior
    private int idade;

    public Barbeiro(String nome, String especialidade, int idade) {
        this.nome = nome;
        this.especialidade = especialidade;
        this.idade = idade;
    }

    // Métodos para os botões de ação
    public String statusDisponivel() { return "O barbeiro " + (nome.isEmpty() ? "escalado" : nome) + " está pronto para o próximo cliente."; }
    public String statusOcupado() { return "Barbeiro em atendimento no momento. Favor aguardar."; }
    public String statusAlmoco() { return "O barbeiro está em horário de intervalo."; }
}