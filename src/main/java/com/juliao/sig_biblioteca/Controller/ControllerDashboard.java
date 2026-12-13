package com.juliao.sig_biblioteca;

import javafx.fxml.FXML;
import javafx.scene.text.Text;

import javax.print.DocFlavor;
import java.util.ResourceBundle;

public class ControllerDashboard {
    @FXML
    private Text lblTotalLivros;

    @FXML
    private Text lblTotalUtentes;

    @FXML
    private Text lblTotalEmprestimos;

    
    public void initialize(DocFlavor.URL url, ResourceBundle rb) {
        // No futuro, chamaremos as DAOs aqui para atualizar os números reais!
        lblTotalLivros.setText("0");
        lblTotalUtentes.setText("0");
        lblTotalEmprestimos.setText("0");
    }
}
