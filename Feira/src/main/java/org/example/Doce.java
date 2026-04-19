package org.example;

public class Doce {
    public String marca;
    public String tipo;
    public String sabor;

    public Doce(String marca, String tipo, String sabor){
        this.marca = marca;
        this.tipo = tipo;
        this.sabor = sabor;
    }

    public String sugestao(){ return "O melhor doce que temos é o Doce de Leite"; }
    public String validade(){ return "O produto está na validade"; }
    public String tipos(){ return "Temos 12 tipos diferentes de doces"; }
}