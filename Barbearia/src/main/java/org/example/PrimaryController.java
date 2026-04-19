package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;

public class PrimaryController {

    @FXML private TabPane tabPane;

    @FXML private TextField fieldNomeCliente, fieldCpfCliente, fieldTelefoneCliente;
    @FXML private TextArea txtCliente;

    @FXML private TextField fieldNomeBarbeiro, fieldEspecialidade, fieldTurno;
    @FXML private TextArea txtBarbeiro;

    @FXML private TextField fieldModeloMaquina, fieldMarcaMaquina, fieldUltimaManutencao;
    @FXML private TextArea txtMaquina;

    // Logs
    private void logCliente(String msg) { txtCliente.appendText(msg + "\n"); }
    private void logBarbeiro(String msg) { txtBarbeiro.appendText(msg + "\n"); }
    private void logMaquina(String msg) { txtMaquina.appendText(msg + "\n"); }

    private void mostrarAlerta(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

    // Navegação
    @FXML private void irParaCliente() { tabPane.getSelectionModel().select(1); }
    @FXML private void irParaBarbeiro() { tabPane.getSelectionModel().select(2); }
    @FXML private void irParaMaquina() { tabPane.getSelectionModel().select(3); }

    // --- Ações CLIENTE (Chamando a classe Cliente) ---
    @FXML private void acaoCorte() {
        Cliente c = new Cliente(fieldNomeCliente.getText(), fieldCpfCliente.getText(), 0);
        logCliente(c.realizarCorte());
    }
    @FXML private void acaoBarba() {
        logCliente(new Cliente("","",0).fazerBarba());
    }
    @FXML private void acaoPagamento() {
        logCliente(new Cliente("","",0).pagar());
    }

    // --- Ações BARBEIRO (Chamando a classe Barbeiro) ---
    @FXML private void acaoDisponivel() {
        Barbeiro b = new Barbeiro(fieldNomeBarbeiro.getText(), "", 0);
        logBarbeiro(b.statusDisponivel());
    }
    @FXML private void acaoOcupado() {
        logBarbeiro(new Barbeiro("","",0).statusOcupado());
    }
    @FXML private void acaoAlmoco() {
        logBarbeiro(new Barbeiro("","",0).statusAlmoco());
    }

    // --- Ações MÁQUINA (Chamando a classe Maquina) ---
    @FXML private void acaoLigar() {
        Maquina m = new Maquina("", "", fieldModeloMaquina.getText());
        logMaquina(m.ligar());
    }
    @FXML private void acaoLimpar() {
        logMaquina(new Maquina("","","").limpar());
    }
    @FXML private void acaoManutencao() {
        logMaquina(new Maquina("","","").manutencao());
    }

    // Métodos de Registro (Limpam os campos)
    @FXML private void registrarCliente() {
        mostrarAlerta("Cliente registrado!");
        fieldNomeCliente.clear(); fieldCpfCliente.clear(); fieldTelefoneCliente.clear();
    }

    @FXML private void registrarBarbeiro() {
        mostrarAlerta("Barbeiro registrado!");
        fieldNomeBarbeiro.clear(); fieldEspecialidade.clear(); fieldTurno.clear();
    }

    @FXML private void registrarMaquina() {
        mostrarAlerta("Máquina registrada!");
        fieldModeloMaquina.clear(); fieldMarcaMaquina.clear(); fieldUltimaManutencao.clear();
    }
}