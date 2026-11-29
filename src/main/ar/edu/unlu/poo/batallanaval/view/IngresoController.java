package main.ar.edu.unlu.poo.batallanaval.view;

import ar.edu.unlu.rmimvc.RMIMVCException;
import ar.edu.unlu.rmimvc.Util;
import ar.edu.unlu.rmimvc.cliente.Cliente;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import main.ar.edu.unlu.poo.batallanaval.cliente.Puertos;
import main.ar.edu.unlu.poo.batallanaval.controller.Controller;

import java.net.URL;
import java.rmi.RemoteException;
import java.util.List;
import java.util.ResourceBundle;

public class IngresoController implements Initializable {
    private Controller controller;

    public void setController(Controller c){
        this.controller = c;
    }

    @FXML
    private TextField txtNombreUsuario;

    @FXML
    private ComboBox<String> cmbIpCliente;

    @FXML
    private TextField txtPuertoCliente;

    @FXML
    private TextField txtIpServidor;

    @FXML
    private TextField txtPuertoServidor;

    @FXML
    private Button btnConectarSala;

    @FXML
    private Label lblErrorNombre;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        List<String> ips = Util.getIpDisponibles();
        ObservableList<String> observable = FXCollections.observableArrayList(ips);
        cmbIpCliente.setItems(observable);
        cmbIpCliente.getSelectionModel().selectFirst();

        txtPuertoCliente.setText(String.valueOf(Puertos.primerLibre(9999)));

        txtIpServidor.setText("127.0.0.1");
        txtPuertoServidor.setText("8888");
    }

    public void conectarse(ActionEvent actionEvent) throws RemoteException {
        String ipCliente = cmbIpCliente.getValue();
        String puertoCliente = txtPuertoCliente.getText();
        String ipServidor = txtIpServidor.getText();
        String puertoServidor = txtPuertoServidor.getText();
        controller.conectarse(txtNombreUsuario.getText(), ipCliente, puertoCliente, ipServidor, puertoServidor);
    }


}
