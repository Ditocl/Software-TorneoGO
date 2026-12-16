package cl.welli.torneogo.controller;

import cl.welli.torneogo.model.Organizador;
import cl.welli.torneogo.model.TLiga;
import cl.welli.torneogo.model.TRelampago;
import cl.welli.torneogo.model.Torneo;
import cl.welli.torneogo.repository.TorneoRepository;
import cl.welli.torneogo.util.Categoria;
import cl.welli.torneogo.util.DatoInvalidoException;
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
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class TorneoController implements Initializable {

    public static Organizador org;

    private final TorneoRepository torRepo = new TorneoRepository();


    private final List<List<Torneo>> Torneos = torRepo.getTorneos(org);
    private final ObservableList<Torneo> torneosRelampago = FXCollections.observableArrayList(Torneos.get(1));
    private final ObservableList<Torneo> torneosLiga = FXCollections.observableArrayList(Torneos.getFirst());

    @FXML
    private TextField buscador;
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

        buscador.textProperty().addListener((_, _, textoNuevo) -> {
            buscar(textoNuevo);
        });

        dpFechaInicio.setDayCellFactory(dp -> new DateCell() {
            @Override
            public void updateItem(LocalDate item, boolean empty) {
                super.updateItem(item, empty);
                setDisable(item.isBefore(LocalDate.now()));
            }
        });

        cbTipo.valueProperty().addListener(e -> mostrarOpcionesTipo(cbTipo.getValue()));
    }

    private void buscar(String texto) {
        ObservableList<Torneo> TLiga = FXCollections.observableArrayList();
        ObservableList<Torneo> TRelampago = FXCollections.observableArrayList();
        if (texto.isEmpty()) {tblLiga.setItems(torneosLiga); tblRelampago.setItems(torneosRelampago); return;}
        for (Torneo t : torneosLiga) {
            if ((t.getNombre().toLowerCase()).contains(texto.toLowerCase().trim())) {
                TLiga.add(t);
            }
        }
        for (Torneo t : torneosRelampago) {
            if ((t.getNombre().toLowerCase()).contains(texto.toLowerCase().trim())) {
                TRelampago.add(t);
            }
        }
        tblLiga.setItems(TLiga);
        tblRelampago.setItems(TRelampago);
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
            refrescarTablas();
            onLimpiar(actionEvent);
            lblMensaje.setText(mensaje);
        } catch (SQLException e) {
            lblMensaje.setText("Error en la base de datos");
        } catch (DatoInvalidoException e) {
            lblMensaje.setText(e.getMessage());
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
            if (ventanaConfirmar("Confirmar eliminación de torneo", "¿Estás seguro que deseas eliminar este torneo?","Esta acción no se puede deshacer.")) {
                torRepo.borrar(sel);
                refrescarTablas();
                onLimpiar(actionEvent);
                lblMensaje.setText("Torneo borrado");
            }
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

    private Torneo crearTorneo(String id) throws DatoInvalidoException {
        if (cbTipo.getValue() == null) throw new DatoInvalidoException("Elige un tipo de torneo");
        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) throw new DatoInvalidoException("Escribe un nombre");
        if (nombre.length() > 20) throw new DatoInvalidoException("El nombre tiene más de 20 caracteres");
        if (dpFechaInicio.getValue() == null) throw new DatoInvalidoException("Elige una fecha de inicio");
        if (cbEstado.getValue() == null) throw new DatoInvalidoException("Elige un estado");
        if (cbCategoria.getValue() == null) throw new DatoInvalidoException("Elige una categoría");

        Date fecha = Date.valueOf(dpFechaInicio.getValue());
        int estado = cbEstado.getValue().ordinal() + 1;
        int categoria = cbCategoria.getValue().ordinal() + 1;

        if (cbTipo.getValue().equals("LIGA")) {
            int jornadas = leerNumero(txtJornadas.getText(), "Las jornadas", 1, 38);
            int arbitros = leerNumero(txtArbitros.getText(), "Los árbitros", 1, 5);
            return new TLiga(id, nombre, fecha, org.getId_org(), estado, categoria, jornadas, arbitros);
        }

        int canchas = leerNumero(txtCantCanchas.getText(), "Las canchas", 1, 10);
        int horas = leerNumero(txtHorasCancha.getText(), "Las horas", 1, 12);
        return new TRelampago(id, nombre, fecha, org.getId_org(), estado, categoria, canchas, horas);
    }


    /** Valida un numero especifico */
    private int leerNumero(String texto, String campo) throws DatoInvalidoException {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new DatoInvalidoException(campo + " deben ser un número");
        }
    }
    /** Valida un rango */
    private int leerNumero(String texto, String campo, int min, int max) throws DatoInvalidoException {
        int numero = leerNumero(texto, campo);
        if (numero < min || numero > max) {
            throw new DatoInvalidoException(campo + " deben estar entre " + min + " y " + max);
        }
        return numero;
    }

    private boolean ventanaConfirmar(String titulo, String texto, String advertencia) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle(titulo);
        alert.setHeaderText(texto);
        alert.setContentText(advertencia);

        ButtonType btnSi = new ButtonType("Confirmar");
        ButtonType btnNo = new ButtonType("Cancelar");

        alert.getButtonTypes().setAll(btnSi,btnNo);

        return alert.showAndWait().orElse(btnNo) == btnSi;
    };


    public void onCerrarSesion(ActionEvent actionEvent) {
        try {
            if (ventanaConfirmar("Cerrar sesión", "¿Estás seguro que deseas cerrar sesión?", "")) {
            Vista.cambiarVista(tblLiga,"vista-login.fxml");}
        } catch (Exception e) {
            System.out.println("Error al cambiar vista " + e);
        }
    }

}
