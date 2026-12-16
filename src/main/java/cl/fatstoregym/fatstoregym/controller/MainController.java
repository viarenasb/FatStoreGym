package cl.fatstoregym.fatstoregym.controller;

import cl.fatstoregym.fatstoregym.dao.FatStoreGymDAO;
import cl.fatstoregym.fatstoregym.dao.FatStoreGymMysqlDAO;
import cl.fatstoregym.fatstoregym.dao.PersistenciaException;
import cl.fatstoregym.fatstoregym.model.*;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import java.time.LocalDate;

public class MainController {

    // Cliente
    @FXML
    private TextField txtRun, txtNombre, txtApePaterno, txtApeMaterno, txtTelefono, txtCorreo;

    // Suscripción
    @FXML
    private ComboBox<String> cbTipo;
    @FXML
    private TextField txtSesiones;
    @FXML
    private DatePicker dpFechaInicio, dpFechaTermino;
    @FXML
    private ComboBox<Estado> cbEstado;
    @FXML
    private CheckBox chkTrainer, chkAccesoSpa;
    @FXML
    private VBox boxMensual, boxAnual;
    @FXML
    private Label lblMensaje;

    // Tabla
    @FXML
    private TableView<Suscripcion> tablaSuscripciones;
    @FXML
    private TableColumn<Suscripcion, Number> colCodigo;
    @FXML
    private TableColumn<Suscripcion, String> colTipo, colRun, colCliente, colFechas, colEstado, colTrainer, colCosto;

    private final ObservableList<Suscripcion> lista = FXCollections.observableArrayList();
    private final FatStoreGymDAO dao = new FatStoreGymMysqlDAO();

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("Mensual", "Anual");
        cbEstado.getItems().addAll(Estado.values());
        cbEstado.setValue(Estado.ACTIVA);

        // se muestra solo si corresponde al tipo elegido
        boxMensual.visibleProperty().bind(cbTipo.valueProperty().isEqualTo("Mensual"));
        boxAnual.visibleProperty().bind(cbTipo.valueProperty().isEqualTo("Anual"));
        boxMensual.managedProperty().bind(boxMensual.visibleProperty());
        boxAnual.managedProperty().bind(boxAnual.visibleProperty());

        // Columnas
        colCodigo.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoSuscripcion()));
        colRun.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente().getRun()));
        colCliente.setCellValueFactory(c -> {
            Cliente cl = c.getValue().getCliente();
            return new SimpleStringProperty(cl.getNombre() + " " + cl.getApellidoPaterno());
        });
        colFechas.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().getFechaInicio() + " → " + c.getValue().getFechaTermino()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado().toString()));
        colTrainer.setCellValueFactory(c ->
                new SimpleStringProperty(c.getValue().isAsignaTrainer() ? "Sí" : "No"));
        colCosto.setCellValueFactory(c ->
                new SimpleStringProperty("$" + String.format("%,d", c.getValue().calcularCostoSuscripcion())));

        tablaSuscripciones.setItems(lista);

        // La fecha de término se calcula automaticamente
        cbTipo.valueProperty().addListener((obs, anterior, nuevo) -> {
            if (nuevo != null && dpFechaInicio.getValue() == null) {
                dpFechaInicio.setValue(LocalDate.now());   // si no hay inicio, usa hoy (dispara el cálculo)
            } else {
                actualizarFechaTermino();
            }
        });
        dpFechaInicio.valueProperty().addListener((obs, anterior, nuevo) -> actualizarFechaTermino());

        cargarSuscripciones();
    }

    @FXML
    protected void onRegistrarClick() {
        try {
            if (cbTipo.getValue() == null) {
                throw new IllegalArgumentException("Seleccione el tipo de suscripción.");
            }

            Cliente cliente = new Cliente(txtRun.getText(), txtNombre.getText(),
                    txtApePaterno.getText(), txtApeMaterno.getText(),
                    txtTelefono.getText(), txtCorreo.getText());

            Suscripcion s;
            if (cbTipo.getValue().equals("Mensual")) {
                s = new SuscripcionMensual(cliente, dpFechaInicio.getValue(), dpFechaTermino.getValue(),
                        chkTrainer.isSelected(), leerSesiones());
            } else {
                s = new SuscripcionAnual(cliente, dpFechaInicio.getValue(), dpFechaTermino.getValue(),
                        chkTrainer.isSelected(), chkAccesoSpa.isSelected());
            }

            if (!dao.guardar(s)) {
                throw new IllegalStateException("No se pudo registrar la suscripción.");
            }
            lista.add(s);

            limpiarFormulario();
            lblMensaje.setText("Suscripción " + s.getCodigo() + " registrada. Costo: $"
                    + String.format("%,d", s.calcularCostoSuscripcion()));
        } catch (IllegalArgumentException | IllegalStateException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    @FXML
    protected void onCancelarEdicionClick() {
        limpiarFormulario();
        lblMensaje.setText("");
    }

    @FXML
    protected void onEditarClick() {
        lblMensaje.setText("Editar: pendiente de implementar.");
    }

    @FXML
    protected void onEliminarClick() {
        Suscripcion seleccionada = tablaSuscripciones.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            lblMensaje.setText("Seleccione una suscripción de la tabla.");
            return;
        }

        try {
            if (dao.eliminar(seleccionada)) {
                lista.remove(seleccionada);
                lblMensaje.setText("Suscripción " + seleccionada.getCodigo() + " eliminada.");
            } else {
                lblMensaje.setText("No se encontró la suscripción en la base de datos.");
            }
        } catch (PersistenciaException e) {
            lblMensaje.setText("Error: " + e.getMessage());
        }
    }

    //Metodos auxiliares
    private int leerSesiones() {
        try {
            return Integer.parseInt(txtSesiones.getText().trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Las sesiones deben ser un número entero.");
        }
    }

    private void limpiarFormulario() {
        txtRun.clear();
        txtNombre.clear();
        txtApePaterno.clear();
        txtApeMaterno.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        txtSesiones.clear();
        cbTipo.setValue(null);
        dpFechaInicio.setValue(null);
        dpFechaTermino.setValue(null);
        chkTrainer.setSelected(false);
        chkAccesoSpa.setSelected(false);
        cbEstado.setValue(Estado.ACTIVA);
    }

    private void actualizarFechaTermino() {
        LocalDate inicio = dpFechaInicio.getValue();
        String tipo = cbTipo.getValue();

        if (inicio == null || tipo == null) {
            dpFechaTermino.setValue(null);
            return;
        }

        dpFechaTermino.setValue(tipo.equals("Mensual")
                ? inicio.plusMonths(1)
                : inicio.plusYears(1));
    }

    private void cargarSuscripciones() {
        try{
            lista.setAll(dao.obtenerSuscripciones());
        } catch (PersistenciaException e) {
            lblMensaje.setText("ERROR: " +  e.getMessage());
        }
    }
}