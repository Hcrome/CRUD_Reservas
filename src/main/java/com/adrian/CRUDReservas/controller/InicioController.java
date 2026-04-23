package com.adrian.CRUDReservas.controller;

import com.adrian.CRUDReservas.dao.RecursoDAO;
import com.adrian.CRUDReservas.dao.UsuarioDAO;
import com.adrian.CRUDReservas.dao.ReservaDAO;
import com.adrian.CRUDReservas.dao.HorarioDAO;
import com.adrian.CRUDReservas.model.Horario;
import com.adrian.CRUDReservas.model.Recurso;
import com.adrian.CRUDReservas.model.Usuario;
import com.adrian.CRUDReservas.model.Reserva;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.List;

public class InicioController implements Initializable {

    // --- TABLA RECURSOS ---
    @FXML
    private TableView<Recurso> tablaRecursos;
    @FXML
    private TableColumn<Recurso, Integer> colId, colCap;
    @FXML
    private TableColumn<Recurso, String> colNombre, colDesc, colUbi;

    // --- FORMULARIO RECURSOS ---
    @FXML
    private TextField txtId, txtNombre, txtDescripcion, txtUbicacion, txtCapacidad, txtIdEliminar;

    // --- TABLA USUARIOS ---
    @FXML
    private TableView<Usuario> tablaUsuarios;
    @FXML
    private TableColumn<Usuario, Integer> colIdUser;
    @FXML
    private TableColumn<Usuario, String> colCorreo, colNombreUser, colFecha, colTipo, colTelefono, colDireccion;

    // --- FORMULARIO USUARIOS ---
    @FXML
    private TextField txtIdUser, txtCorreo, txtPass, txtNombreUser, txtTelefono, txtDireccion, txtIdEliminarUser;
    @FXML
    private DatePicker txtFecha;
    @FXML
    private ComboBox<String> comboTipo;

    // --- TABLA RESERVAS ---
    @FXML
    private TableView<Reserva> tablaReservas;
    @FXML
    private TableColumn<Reserva, Integer> colResRecurso, colResLocal, colResUsuario, colResPlazas;
    @FXML
    private TableColumn<Reserva, String> colResFecha, colResInicio, colResFin, colResMotivo, colResObs;
    @FXML
    private TableColumn<Reserva, Double> colResCoste;

    // --- FORMULARIO RESERVAS ---
    @FXML
    private TextField txtIdRecursoRes, txtIdReservaLocalRes, txtIdUsuarioRes;
    @FXML
    private DatePicker dpFechaRes;
    @FXML
    private TextField txtHoraInicioRes, txtHoraFinRes, txtCosteRes, txtPlazasRes, txtMotivoRes, txtObsRes;
    @FXML
    private TextField txtIdRecursoEliminar, txtIdLocalEliminar;

    // --- TABLA HORARIOS ---
    @FXML private TableView<Horario> tablaHorarios;
    @FXML private TableColumn<Horario, Integer> colHorId;
    @FXML private TableColumn<Horario, String> colHorDia, colHorInicio, colHorFin;

    // --- FORMULARIO HORARIOS ---
    @FXML private TextField txtHorId, txtHorDia, txtHorInicio, txtHorFin, txtHorIdEliminar;

    // --- DAOs ---
    private RecursoDAO recursoDAO = new RecursoDAO();
    private UsuarioDAO usuarioDAO = new UsuarioDAO();
    private ReservaDAO reservaDAO = new ReservaDAO();
    private HorarioDAO horarioDAO = new HorarioDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // 1. Recursos
        configurarColumnasRecursos();
        cargarDatosRecursos();
        configurarListenerRecursos();

        // 2. Usuarios
        configurarColumnasUsuarios();
        cargarDatosUsuarios();
        configurarListenerUsuarios();

        // 2.1 Combo Tipo Usuario
        comboTipo.setItems(FXCollections.observableArrayList("Administrador", "Normal"));
        comboTipo.valueProperty().addListener((obs, viejo, nuevo) -> {
            txtDireccion.setDisable("Administrador".equals(nuevo));
            if ("Administrador".equals(nuevo)) txtDireccion.clear();
        });

        // 3. Reservas
        configurarColumnasReservas();
        cargarDatosReservas();
        configurarListenerReservas();

        // 4. Horarios
        configurarColumnasHorarios();
        configurarListenerHorarios();
        cargarDatosHorarios();
    }

    // =========================================================================
    // LÓGICA DE RECURSOS
    // =========================================================================

    private void configurarColumnasRecursos() {
        colId.setCellValueFactory(cell -> cell.getValue().idRecursoProperty().asObject());
        colNombre.setCellValueFactory(cell -> cell.getValue().nombreProperty());
        colDesc.setCellValueFactory(cell -> cell.getValue().descripcionProperty());
        colUbi.setCellValueFactory(cell -> cell.getValue().ubicacionProperty());
        colCap.setCellValueFactory(cell -> cell.getValue().capacidadProperty().asObject());
    }

    private void configurarListenerRecursos() {
        tablaRecursos.getSelectionModel().selectedItemProperty().addListener((obs, old, newSel) -> {
            if (newSel != null) {
                txtId.setText(String.valueOf(newSel.getIdRecurso()));
                txtNombre.setText(newSel.getNombre());
                txtDescripcion.setText(newSel.getDescripcion());
                txtUbicacion.setText(newSel.getUbicacion());
                txtCapacidad.setText(String.valueOf(newSel.getCapacidad()));
                txtId.setEditable(false);
            }
        });
    }

    private void cargarDatosRecursos() {
        tablaRecursos.setItems(FXCollections.observableArrayList(recursoDAO.obtenerTodos()));
    }

    @FXML
    private void handleGuardar() {
        try {
            Recurso r = new Recurso(Integer.parseInt(txtId.getText()), txtNombre.getText(),
                    txtDescripcion.getText(), txtUbicacion.getText(), Integer.parseInt(txtCapacidad.getText()));
            recursoDAO.guardar(r);
            cargarDatosRecursos();
            handleLimpiar();
        } catch (Exception e) {
            System.out.println("Error Recursos: " + e.getMessage());
        }
    }

    @FXML
    private void handleBuscar() {
        tablaRecursos.setItems(FXCollections.observableArrayList(recursoDAO.buscarMulticriterio(
                txtId.getText(), txtNombre.getText(), txtDescripcion.getText(), txtUbicacion.getText(), txtCapacidad.getText())));
    }

    @FXML
    private void handleEliminar() {
        if (!txtIdEliminar.getText().isEmpty()) {
            recursoDAO.eliminar(Integer.parseInt(txtIdEliminar.getText()));
            cargarDatosRecursos();
        }
    }

    @FXML
    private void handleLimpiar() {
        txtId.clear();
        txtNombre.clear();
        txtDescripcion.clear();
        txtUbicacion.clear();
        txtCapacidad.clear();
        txtIdEliminar.clear();
        txtId.setEditable(true);
        cargarDatosRecursos();
    }

    // =========================================================================
    // LÓGICA DE USUARIOS
    // =========================================================================

    private void configurarColumnasUsuarios() {
        colIdUser.setCellValueFactory(cell -> cell.getValue().idUsuarioProperty().asObject());
        colCorreo.setCellValueFactory(cell -> cell.getValue().correoProperty());
        colNombreUser.setCellValueFactory(cell -> cell.getValue().nombreUsuarioProperty());
        colFecha.setCellValueFactory(cell -> cell.getValue().fechaProperty());
        colTipo.setCellValueFactory(cell -> cell.getValue().tipoUsuarioProperty());
        colTelefono.setCellValueFactory(cell -> cell.getValue().telefonoProperty());
        colDireccion.setCellValueFactory(cell -> cell.getValue().direccionProperty());
    }

    private void configurarListenerUsuarios() {
        tablaUsuarios.getSelectionModel().selectedItemProperty().addListener((obs, old, newSel) -> {
            if (newSel != null) {
                txtIdUser.setText(String.valueOf(newSel.getIdUsuario()));
                txtCorreo.setText(newSel.getCorreo());
                txtPass.setText(newSel.getContraseña());
                txtNombreUser.setText(newSel.getNombreUsuario());
                txtTelefono.setText(newSel.getTelefono());
                txtDireccion.setText(newSel.getDireccion());
                if (newSel.getFecha() != null && !newSel.getFecha().isEmpty())
                    txtFecha.setValue(java.time.LocalDate.parse(newSel.getFecha()));
                comboTipo.setValue(newSel.getTipoUsuario());
                txtIdUser.setEditable(false);
            }
        });
    }

    private void cargarDatosUsuarios() {
        tablaUsuarios.setItems(FXCollections.observableArrayList(usuarioDAO.obtenerTodos()));
    }

    @FXML
    private void handleGuardarUser() {
        try {
            if (txtPass.getText().trim().isEmpty()) {
                new Alert(Alert.AlertType.WARNING, "Contraseña obligatoria").showAndWait();
                return;
            }
            Usuario u = new Usuario(Integer.parseInt(txtIdUser.getText()), txtCorreo.getText(), txtPass.getText(),
                    txtNombreUser.getText(), (txtFecha.getValue() != null ? txtFecha.getValue().toString() : ""),
                    comboTipo.getValue(), txtTelefono.getText(), txtDireccion.getText());
            usuarioDAO.guardar(u);
            cargarDatosUsuarios();
            handleLimpiarUser();
        } catch (Exception e) {
            System.out.println("Error Usuarios: " + e.getMessage());
        }
    }

    @FXML
    private void handleBuscarUser() {
        tablaUsuarios.setItems(FXCollections.observableArrayList(usuarioDAO.buscarMulticriterio(
                txtIdUser.getText(), txtCorreo.getText(), txtNombreUser.getText(),
                comboTipo.getValue(), (txtFecha.getValue() != null ? txtFecha.getValue().toString() : ""),
                txtTelefono.getText(), txtDireccion.getText())));
    }

    @FXML
    private void handleEliminarUser() {
        if (!txtIdEliminarUser.getText().isEmpty()) {
            usuarioDAO.eliminar(Integer.parseInt(txtIdEliminarUser.getText()));
            cargarDatosUsuarios();
        }
    }

    @FXML
    private void handleLimpiarUser() {
        txtIdUser.clear();
        txtCorreo.clear();
        txtPass.clear();
        txtNombreUser.clear();
        txtTelefono.clear();
        txtDireccion.clear();
        txtFecha.setValue(null);
        comboTipo.setValue(null);
        txtIdEliminarUser.clear();
        txtIdUser.setEditable(true);
        cargarDatosUsuarios();
    }

    // =========================================================================
    // LÓGICA DE RESERVAS
    // =========================================================================

    private void configurarColumnasReservas() {
        colResRecurso.setCellValueFactory(cell -> cell.getValue().idRecursoProperty().asObject());
        colResLocal.setCellValueFactory(cell -> cell.getValue().idReservaLocalProperty().asObject());
        colResUsuario.setCellValueFactory(cell -> cell.getValue().idUsuarioProperty().asObject());
        colResFecha.setCellValueFactory(cell -> cell.getValue().fechaProperty());
        colResInicio.setCellValueFactory(cell -> cell.getValue().horaInicioProperty());
        colResFin.setCellValueFactory(cell -> cell.getValue().horaFinProperty());
        colResCoste.setCellValueFactory(cell -> cell.getValue().costeProperty().asObject());
        colResPlazas.setCellValueFactory(cell -> cell.getValue().numeroPlazasProperty().asObject());
        colResMotivo.setCellValueFactory(cell -> cell.getValue().motivoProperty());
        colResObs.setCellValueFactory(cell -> cell.getValue().observacionesProperty());
    }

    private void configurarListenerReservas() {
        tablaReservas.getSelectionModel().selectedItemProperty().addListener((obs, old, newSel) -> {
            if (newSel != null) {
                txtIdRecursoRes.setText(String.valueOf(newSel.getIdRecurso()));
                txtIdReservaLocalRes.setText(String.valueOf(newSel.getIdReservaLocal()));
                txtIdUsuarioRes.setText(String.valueOf(newSel.getIdUsuario()));
                if (newSel.getFecha() != null && !newSel.getFecha().isEmpty())
                    dpFechaRes.setValue(java.time.LocalDate.parse(newSel.getFecha()));
                txtHoraInicioRes.setText(newSel.getHoraInicio());
                txtHoraFinRes.setText(newSel.getHoraFin());
                txtCosteRes.setText(String.valueOf(newSel.getCoste()));
                txtPlazasRes.setText(String.valueOf(newSel.getNumeroPlazas()));
                txtMotivoRes.setText(newSel.getMotivo());
                txtObsRes.setText(newSel.getObservaciones());

                txtIdRecursoRes.setEditable(false);
                txtIdReservaLocalRes.setEditable(false);
            }
        });
    }

    private void cargarDatosReservas() {
        if (reservaDAO != null && tablaReservas != null) {
            tablaReservas.setItems(FXCollections.observableArrayList(reservaDAO.obtenerTodas()));
        }
    }

    // He dejado solo este, que lo usaremos para limpiar tras guardar o eliminar
    private void limpiarFormularioReserva() {
        txtIdRecursoRes.clear();
        txtIdReservaLocalRes.clear();
        txtIdUsuarioRes.clear();
        dpFechaRes.setValue(null);
        txtHoraInicioRes.clear();
        txtHoraFinRes.clear();
        txtCosteRes.clear();
        txtPlazasRes.clear();
        txtMotivoRes.clear();
        txtObsRes.clear();
        txtIdRecursoEliminar.clear();
        txtIdLocalEliminar.clear();
        txtIdRecursoRes.setEditable(true);
        txtIdReservaLocalRes.setEditable(true);
    }

    @FXML
    private void handleGuardarReserva() {
        try {
            Reserva r = new Reserva(
                    Integer.parseInt(txtIdRecursoRes.getText()),
                    Integer.parseInt(txtIdReservaLocalRes.getText()),
                    Integer.parseInt(txtIdUsuarioRes.getText()),
                    (dpFechaRes.getValue() != null ? dpFechaRes.getValue().toString() : ""),
                    txtHoraInicioRes.getText(), txtHoraFinRes.getText(),
                    Double.parseDouble(txtCosteRes.getText()),
                    Integer.parseInt(txtPlazasRes.getText()),
                    txtMotivoRes.getText(), txtObsRes.getText(),
                    "", ""
            );
            reservaDAO.guardar(r);
            cargarDatosReservas();
            limpiarFormularioReserva();
        } catch (Exception e) {
            System.out.println("Error al guardar reserva: " + e.getMessage());
        }
    }

    @FXML
    private void handleBuscarReserva() {
        String idRec = txtIdRecursoRes.getText();
        String idLoc = txtIdReservaLocalRes.getText();
        String idUser = txtIdUsuarioRes.getText();
        String fecha = (dpFechaRes.getValue() != null) ? dpFechaRes.getValue().toString() : "";

        List<Reserva> resultados = reservaDAO.buscarReservas(idRec, idLoc, idUser, fecha);
        tablaReservas.setItems(FXCollections.observableArrayList(resultados));
    }

    @FXML
    private void handleEliminarReserva() {
        try {
            int idRec = Integer.parseInt(txtIdRecursoEliminar.getText());
            int idLoc = Integer.parseInt(txtIdLocalEliminar.getText());

            reservaDAO.eliminar(idRec, idLoc);

            cargarDatosReservas();
            limpiarFormularioReserva();
            System.out.println("Eliminado correctamente");
        } catch (Exception e) {
            System.out.println("Error al eliminar: rellena los dos campos de ID.");
        }
    }

    // =========================================================================
    // LÓGICA DE HORARIOS
    // =========================================================================

    private void configurarColumnasHorarios() {
        colHorId.setCellValueFactory(cell -> cell.getValue().idHorarioProperty().asObject());
        colHorDia.setCellValueFactory(cell -> cell.getValue().diaSemanaProperty());
        colHorInicio.setCellValueFactory(cell -> cell.getValue().horaInicioProperty());
        colHorFin.setCellValueFactory(cell -> cell.getValue().horaFinProperty());
    }

    private void configurarListenerHorarios() {
        tablaHorarios.getSelectionModel().selectedItemProperty().addListener((obs, old, newSel) -> {
            if (newSel != null) {
                txtHorId.setText(String.valueOf(newSel.getIdHorario()));
                txtHorDia.setText(newSel.getDiaSemana());
                txtHorInicio.setText(newSel.getHoraInicio());
                txtHorFin.setText(newSel.getHoraFin());

                // Bloqueamos el ID para evitar que lo cambien al editar
                txtHorId.setEditable(false);
            }
        });
    }

    private void cargarDatosHorarios() {
        if (horarioDAO != null && tablaHorarios != null) {
            tablaHorarios.setItems(FXCollections.observableArrayList(horarioDAO.obtenerTodos()));
        }
    }

    private void limpiarFormularioHorario() {
        txtHorId.clear();
        txtHorDia.clear();
        txtHorInicio.clear();
        txtHorFin.clear();
        txtHorIdEliminar.clear();
        txtHorId.setEditable(true);
    }

    @FXML
    private void handleGuardarHorario() {
        try {
            Horario h = new Horario(
                    Integer.parseInt(txtHorId.getText()),
                    txtHorDia.getText(),
                    txtHorInicio.getText(),
                    txtHorFin.getText()
            );
            horarioDAO.guardar(h);
            cargarDatosHorarios();
            limpiarFormularioHorario();
            System.out.println("Horario guardado/actualizado.");
        } catch (Exception e) {
            System.out.println("Error al guardar: revisa que el ID sea un número.");
        }
    }

    @FXML
    private void handleBuscarHorario() {
        String id = txtHorId.getText();
        String dia = txtHorDia.getText();
        String ini = txtHorInicio.getText();
        String fin = txtHorFin.getText();

        List<Horario> resultados = horarioDAO.buscarMulticriterio(id, dia, ini, fin);
        tablaHorarios.setItems(FXCollections.observableArrayList(resultados));
    }

    @FXML
    private void handleEliminarHorario() {
        try {
            int id = Integer.parseInt(txtHorIdEliminar.getText());
            if (horarioDAO.eliminar(id)) {
                cargarDatosHorarios();
                limpiarFormularioHorario();
                System.out.println("Horario eliminado.");
            }
        } catch (Exception e) {
            System.out.println("Error: introduce un ID válido para eliminar.");
        }
    }
}