package cl.welli.torneogo.controller;

import cl.welli.torneogo.model.Organizador;
import cl.welli.torneogo.repository.OrganizadorRepository;
import cl.welli.torneogo.util.Vista;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField txtCorreo;

    @FXML
    private TextField txtClave;

    @FXML
    private Label lblMensajeLogin;

    OrganizadorRepository OrgRepo = new OrganizadorRepository();

    public void onIngresar(ActionEvent actionEvent) {
        String correo = txtCorreo.getText();
        String clave = txtClave.getText();
        try {
            Organizador org = OrgRepo.inicioSesion(correo,clave);
            TorneoController.org = org;
            Vista.cambiarVista(txtCorreo,"vista-añadir-torneo.fxml");
        } catch (Exception e) {
            System.out.printf("Error al cambiar vista" + e);
        }
        lblMensajeLogin.setText("Credenciales inválidas");

    }
}
