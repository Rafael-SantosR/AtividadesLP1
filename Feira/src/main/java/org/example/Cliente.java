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

    public String genero(){ return "Cliente é Homem"; }
    public String recusar(){ return "Mandar cliente embora"; }
    public String voltar(){ return "Chamar o cliente novamente"; }
}