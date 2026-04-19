package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;

public class PrimaryController {

    @FXML private TabPane tabPane;

    // Campos para Doce
    @FXML private TextField fieldMarcaDoce;
    @FXML private TextField fieldTipoDoce;
    @FXML private TextField fieldSaborDoce;
    @FXML private TextArea txtDoce; // ID no Scene Builder deve ser txtDoce

    // Campos para Fruta
    @FXML private TextField fieldNomeFruta;
    @FXML private TextField fieldPesoFruta;
    @FXML private TextField fieldPrecoFruta;
    @FXML private TextArea txtFruta; // ID no Scene Builder deve ser txtFruta

    // Campos para Cliente
    @FXML private TextField fieldNomeCliente;
    @FXML private TextField fieldCpfCliente;
    @FXML private TextField fieldIdadeCliente;
    @FXML private TextArea txtCliente; // ID no Scene Builder deve ser txtCliente

    // Métodos Auxiliares de Log
    private void registrarLogDoce(String mensagem) {
        if (txtDoce != null) txtDoce.appendText(mensagem + "\n");
        System.out.println("DOCE: " + mensagem);
    }

    private void registrarLogFruta(String mensagem) {
        if (txtFruta != null) txtFruta.appendText(mensagem + "\n");
        System.out.println("FRUTA: " + mensagem);
    }

    private void registrarLogCliente(String mensagem) {
        if (txtCliente != null) txtCliente.appendText(mensagem + "\n");
        System.out.println("CLIENTE: " + mensagem);
    }

    private void mostrarAlerta(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Sucesso");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    // Navegação entre abas
    @FXML private void irParaDoce() { tabPane.getSelectionModel().select(1); }
    @FXML private void irParaFruta() { tabPane.getSelectionModel().select(2); }
    @FXML private void irParaCliente() { tabPane.getSelectionModel().select(3); }

    // --- Ações para DOCE ---
    @FXML private void acaoSugestao() { registrarLogDoce(new Doce("","","").sugestao()); }
    @FXML private void acaoValidade() { registrarLogDoce(new Doce("","","").validade()); }
    @FXML private void acaoTipos() { registrarLogDoce(new Doce("","","").tipos()); }

    @FXML private void registrarDoce() {
        mostrarAlerta("Doce registrado com sucesso!");
        fieldMarcaDoce.clear();
        fieldTipoDoce.clear();
        fieldSaborDoce.clear();
    }

    // --- Ações para FRUTA ---
    @FXML private void acaoMelhor() { registrarLogFruta(new Fruta("", 0, 0).melhor()); }
    @FXML private void acaoPodre() { registrarLogFruta(new Fruta("", 0, 0).podre()); }
    @FXML private void acaoQuantidade() { registrarLogFruta(new Fruta("", 0, 0).quantidade()); }

    @FXML private void registrarFruta() {
        mostrarAlerta("Fruta registrada com sucesso!");
        fieldNomeFruta.clear();
        fieldPesoFruta.clear();
        fieldPrecoFruta.clear();
    }

    // --- Ações para CLIENTE ---
    @FXML private void acaoGenero() { registrarLogCliente(new Cliente("","",0).genero()); }
    @FXML private void acaoRecusar() { registrarLogCliente(new Cliente("","",0).recusar()); }
    @FXML private void acaoVoltar() { registrarLogCliente(new Cliente("","",0).voltar()); }

    @FXML private void registrarCliente() {
        mostrarAlerta("Cliente registrado com sucesso!");
        fieldNomeCliente.clear();
        fieldCpfCliente.clear();
        fieldIdadeCliente.clear();
    }
}


