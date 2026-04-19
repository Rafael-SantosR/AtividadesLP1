package org.example;

public class Maquina {
    public String marca;
    public String cor;
    public String modelo;

    public Maquina(String marca, String cor, String modelo){
        this.marca = marca;
        this.cor = cor;
        this.modelo = modelo;
    }

    // Métodos para os botões de ação
    public String ligar() { return "Máquina " + (modelo.isEmpty() ? "" : modelo) + " ligada (110v)."; }
    public String limpar() { return "Iniciando esterilização e limpeza das lâminas."; }
    public String manutencao() { return "Atenção: Máquina necessita de lubrificação."; }
}