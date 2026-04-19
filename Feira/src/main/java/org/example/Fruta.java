package org.example;

public class Fruta {
    private String nome;
    private float peso;
    private float preco;

    public Fruta(String nome, float peso, float preco) {
        this.nome = nome;
        this.peso = peso;
        this.preco = preco;
    }

    public String melhor(){ return "A melhor fruta é o maracujá"; }
    public String podre(){ return "A fruta NÃO está podre"; }
    public String quantidade(){ return "Temos 12 tipos diferentes de frutas"; }
}