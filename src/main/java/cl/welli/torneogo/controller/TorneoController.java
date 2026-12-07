package cl.welli.torneogo.controller;

import cl.welli.torneogo.model.Organizador;
import cl.welli.torneogo.model.TLiga;
import cl.welli.torneogo.model.TRelampago;
import cl.welli.torneogo.model.Torneo;
import cl.welli.torneogo.repository.TorneoRepository;
import cl.welli.torneogo.util.Categoria;
import cl.welli.torneogo.util.Estado;
import cl.welli.torneogo.util.Vista;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableSet;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class TorneoController implements Initializable {

    public static Organizador org;

    private TorneoRepository torRepo = new TorneoRepository();

    private ObservableList<Torneo> torneosRelampago = FXCollections.observableArrayList(torRepo.getTorneos(org).get(1));
    private ObservableList<Torneo> torneosLiga = FXCollections.observableArrayList(torRepo.getTorneos(org).get(0));
    @FXML
    private TableView<Torneo> tblLiga;
    @FXML
    private TableColumn<TLiga, String> colLigaId;
    @FXML
    private TableColumn<TLiga, String> colLigaNombre;
    @FXML
    private TableColumn<TLiga, String> colLigaFecha;
    @FXML
    private TableColumn<TLiga, String> colLigaEstado;
    @FXML
    private TableColumn<TLiga, String> colLigaCategoria;
    @FXML
    private TableColumn<TLiga, Integer> colLigaJornadas;
    @FXML
    private TableColumn<TLiga, Integer> colLigaArbitros;
    @FXML
    private TableColumn<TLiga, String> colLigaCosto;

    @FXML
    private TableView<Torneo> tblRelampago;
    @FXML
    private TableColumn<TRelampago, String> colRelId;
    @FXML
    private TableColumn<TRelampago, String> colRelNombre;
    @FXML
    private TableColumn<TRelampago, String> colRelFecha;
    @FXML
    private TableColumn<TRelampago, String> colRelEstado;
    @FXML
    private TableColumn<TRelampago, String> colRelCategoria;
    @FXML
    private TableColumn<TRelampago, Integer> colRelCanchas;
    @FXML
    private TableColumn<TRelampago, Integer> colRelHoras;
    @FXML
    private TableColumn<TRelampago, String> colRelCosto;

    @FXML
    private Label lblSesion;

    @FXML
    private ComboBox<String> cbTipo;
    @FXML
    private TextField txtNombre;
    @FXML
    private DatePicker dpFechaInicio;
    @FXML
    private ComboBox<Estado> cbEstado;
    @FXML
    private ComboBox<Categoria> cbCategoria;
    @FXML
    private TextField txtJornadas;
    @FXML
    private TextField txtArbitros;
    @FXML
    private TextField txtCantCanchas;
    @FXML
    private TextField txtHorasCancha;
    @FXML
    private TitledPane paneLiga;
    @FXML
    private TitledPane paneRelampago;
    @FXML
    private Label lblMensaje;
    @FXML
    private Button btnGuardar;
    @FXML
    private TabPane tabTorneos;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarLigas();
        cargarRelampagos();
        labelSesion();

        cbTipo.getItems().addAll("Liga", "Relámpago");
        cbEstado.getItems().addAll(Estado.values());
        cbCategoria.getItems().addAll(Categoria.values());

    }

    private void labelSesion() {
        lblSesion.setText("Sesión: "+org.getNombre_org() + " <"+org.getCorreo_org()+">");
    }

    private void cargarLigas() {
        tblLiga.setItems(torneosLiga);
        colLigaId.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getId()));
        colLigaNombre.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getNombre()));
        colLigaFecha.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getFechaInicio().toString()));
        colLigaEstado.setCellValueFactory(c ->
                new SimpleStringProperty(Estado.getDescripcion(c.getValue().getEstado())));
        colLigaCategoria.setCellValueFactory(c ->
                new SimpleStringProperty(Categoria.getDescripcion(c.getValue().getCategoria())));
        colLigaJornadas.setCellValueFactory(c ->
                new SimpleObjectProperty<>(c.getValue().getJornadas()));
        colLigaArbitros.setCellValueFactory(c ->
                new SimpleObjectProperty<>(c.getValue().getArbitros()));
        colLigaCosto.setCellValueFactory(c ->
                new SimpleObjectProperty<>(toDinero(c.getValue().calcularCosto())));
    }

    private void cargarRelampagos() {
        tblRelampago.setItems(torneosRelampago);
        colRelId.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getId()));
        colRelNombre.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getNombre()));
        colRelFecha.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getFechaInicio().toString()));
        colRelEstado.setCellValueFactory(c ->
                new SimpleStringProperty(Estado.getDescripcion(c.getValue().getEstado())));
        colRelCategoria.setCellValueFactory(c ->
                new SimpleStringProperty(Categoria.getDescripcion(c.getValue().getCategoria())));
        colRelCanchas.setCellValueFactory(c ->
                new SimpleObjectProperty<>(c.getValue().getCanchas()));
        colRelHoras.setCellValueFactory(c ->
                new SimpleObjectProperty<>(c.getValue().getHoras()));
        colRelCosto.setCellValueFactory(c ->
                new SimpleObjectProperty<>(toDinero(c.getValue().calcularCosto())));
    }

    private String toDinero(double monto) {
        NumberFormat formato = NumberFormat.getCurrencyInstance(
                new Locale("es", "CL")
        );
        return formato.format(monto);
    }

    private void refrescarTablas() {
        torneosLiga.setAll(torRepo.getTorneos(org).get(0));
        torneosRelampago.setAll(torRepo.getTorneos(org).get(1));
    }


    public void onGuardar(ActionEvent actionEvent) {
    }

    public void onLimpiar(ActionEvent actionEvent) {
    }

    public void onEditar(ActionEvent actionEvent) {
    }

    public void onBorrar(ActionEvent actionEvent) {
    }


    public void onCerrarSesion(ActionEvent actionEvent) {
        try {
            Vista.cambiarVista(tblLiga,"vista-login.fxml");
        } catch (Exception e) {
            System.out.println("Error al cambiar vista " + e);
        }
    }
}
