package cl.welli.torneogo.controller;

import cl.welli.torneogo.model.Organizador;
import cl.welli.torneogo.model.TLiga;
import cl.welli.torneogo.model.TRelampago;
import cl.welli.torneogo.model.Torneo;
import cl.welli.torneogo.repository.TorneoRepository;
import cl.welli.torneogo.util.Categoria;
import cl.welli.torneogo.util.Estado;
import cl.welli.torneogo.util.Vista;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.LocalDate;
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
    @FXML
    private Button btnLimpiar;

    private Torneo torneoSeleccionado;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarLigas();
        cargarRelampagos();
        labelSesion();

        cbTipo.getItems().addAll("LIGA", "RELAMPAGO");
        cbEstado.getItems().addAll(Estado.values());
        cbCategoria.getItems().addAll(Categoria.values());

        dpFechaInicio.setDayCellFactory(dp -> new DateCell() {
            @Override
            public void updateItem(LocalDate item, boolean empty) {
                super.updateItem(item, empty);
                setDisable(item.isBefore(LocalDate.now()));
            }
        });

        cbTipo.valueProperty().addListener(e -> mostrarOpcionesTipo(cbTipo.getValue()));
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
        try {
            String mensaje;
            if (torneoSeleccionado == null) {
                torRepo.agregar(crearTorneo(torRepo.siguienteId()));
                mensaje = "Torneo agregado.";
            } else {
                torRepo.actualizar(crearTorneo(torneoSeleccionado.getId()));
                mensaje = "Torneo actualizado";
            }
            Torneo t = crearTorneo(torRepo.siguienteId());
            torRepo.agregar(t);
            refrescarTablas();
            onLimpiar(actionEvent);
            lblMensaje.setText(mensaje);
        } catch (SQLException e) {
            lblMensaje.setText("Error en la base de datos");
        } catch (Exception e) {
            lblMensaje.setText("Datos inválidos, revisa los campos");
        }
    }

    public void onLimpiar(ActionEvent actionEvent) {
        cbTipo.setValue(null);
        cbTipo.setDisable(false);
        txtNombre.clear();
        dpFechaInicio.setValue(null);
        cbEstado.setValue(null);
        cbCategoria.setValue(null);
        txtJornadas.clear();
        txtArbitros.clear();
        txtCantCanchas.clear();
        txtHorasCancha.clear();
        lblMensaje.setText("");
        mostrarOpcionesTipo(null);
        torneoSeleccionado = null;
        btnGuardar.setText("Agregar Torneo");
        btnLimpiar.setText("Limpiar");
    }

    private void mostrarOpcionesTipo(String tipo) {
        boolean esLiga = "LIGA".equals(tipo);
        boolean esRelampago = "RELAMPAGO".equals(tipo);
        paneLiga.setDisable(esRelampago);
        paneRelampago.setDisable(esLiga);
    }

    public void onEditar(ActionEvent actionEvent) {
        onLimpiar(actionEvent);
        Torneo t = getSeleccionado();
        if (t == null) {
            lblMensaje.setText("Selecciona un torneo");
            return;
        }
        llenarFormulario(t);
        torneoSeleccionado = t;
        cbTipo.setDisable(true);
        btnGuardar.setText("Editar Torneo");
        btnLimpiar.setText("Cancelar");
        mostrarOpcionesTipo(t.getTipo());
    }

    public void onBorrar(ActionEvent actionEvent) {
        Torneo sel = getSeleccionado();
        if (sel == null) {
            lblMensaje.setText("Selecciona un torneo");
            return;
        }
        try {
            torRepo.borrar(sel);
            refrescarTablas();
            onLimpiar(actionEvent);
            lblMensaje.setText("Torneo borrado");
        } catch (SQLException e) {
            lblMensaje.setText("Error en la base de datos");
        }
    }

    private Torneo getSeleccionado() {
        if (tabTorneos.getSelectionModel().getSelectedIndex() == 0) {
            return tblLiga.getSelectionModel().getSelectedItem();
        }
        return tblRelampago.getSelectionModel().getSelectedItem();
    }

    private void llenarFormulario(Torneo t) {
        cbTipo.setValue(t.getTipo());
        txtNombre.setText(t.getNombre());
        System.out.println(t.getFechaInicio());
        dpFechaInicio.setValue(t.getFechaInicio().toLocalDate());
        cbEstado.setValue(Estado.values()[t.getEstado()-1]);
        cbCategoria.setValue(Categoria.values()[t.getCategoria()-1]);
        if (t instanceof TLiga liga) {
            txtJornadas.setText(""+liga.getJornadas());
            txtArbitros.setText(""+liga.getArbitros());
        } else if (t instanceof TRelampago rel) {
            txtCantCanchas.setText(""+rel.getCanchas());
            txtHorasCancha.setText(""+rel.getHoras());
        }
    }

    private Torneo crearTorneo(String id) throws Exception {
        String tipo = cbTipo.getValue();
        String nombre = txtNombre.getText();
        Date fecha = Date.valueOf(dpFechaInicio.getValue());
        int estado = cbEstado.getValue().ordinal() + 1;
        int categoria = cbCategoria.getValue().ordinal() + 1;

        if (nombre.isEmpty() || nombre.length() > 20) {
            throw new Exception();
        }

        if (tipo.equals("LIGA")) {
            int jornadas = Integer.parseInt(txtJornadas.getText());
            int arbitros = Integer.parseInt(txtArbitros.getText());
            if (jornadas < 1 || jornadas > 38 || arbitros < 1 || arbitros > 5) {
                throw new Exception();
            }
            return new TLiga(id, nombre, fecha, org.getId_org(), estado, categoria, jornadas, arbitros);
        }

        int canchas = Integer.parseInt(txtCantCanchas.getText());
        int horas = Integer.parseInt(txtHorasCancha.getText());
        if (canchas < 1 || canchas > 10 || horas < 1 || horas > 12) {
            throw new Exception();
        }
        return new TRelampago(id, nombre, fecha, org.getId_org(), estado, categoria, canchas, horas);
    }


    public void onCerrarSesion(ActionEvent actionEvent) {
        try {
            Vista.cambiarVista(tblLiga,"vista-login.fxml");
        } catch (Exception e) {
            System.out.println("Error al cambiar vista " + e);
        }
    }
}
