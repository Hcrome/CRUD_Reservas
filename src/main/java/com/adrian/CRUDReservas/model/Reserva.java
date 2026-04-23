package com.adrian.CRUDReservas.model;

import javafx.beans.property.*;

public class Reserva {
    private final IntegerProperty idRecurso;
    private final IntegerProperty idReservaLocal;
    private final IntegerProperty idUsuario;
    private final StringProperty fecha;
    private final StringProperty horaInicio;
    private final StringProperty horaFin;
    private final DoubleProperty coste;
    private final IntegerProperty numeroPlazas;
    private final StringProperty motivo;
    private final StringProperty observaciones;

    // Extras para la interfaz (Nombres cargados vía JOIN)
    private final StringProperty nombreRecurso;
    private final StringProperty nombreUsuario;

    public Reserva(int idRecurso, int idReservaLocal, int idUsuario, String fecha, String horaInicio,
                   String horaFin, double coste, int numeroPlazas, String motivo, String observaciones,
                   String nombreRecurso, String nombreUsuario) {
        this.idRecurso = new SimpleIntegerProperty(idRecurso);
        this.idReservaLocal = new SimpleIntegerProperty(idReservaLocal);
        this.idUsuario = new SimpleIntegerProperty(idUsuario);
        this.fecha = new SimpleStringProperty(fecha);
        this.horaInicio = new SimpleStringProperty(horaInicio);
        this.horaFin = new SimpleStringProperty(horaFin);
        this.coste = new SimpleDoubleProperty(coste);
        this.numeroPlazas = new SimpleIntegerProperty(numeroPlazas);
        this.motivo = new SimpleStringProperty(motivo);
        this.observaciones = new SimpleStringProperty(observaciones);
        this.nombreRecurso = new SimpleStringProperty(nombreRecurso);
        this.nombreUsuario = new SimpleStringProperty(nombreUsuario);
    }

    // --- idRecurso ---
    public int getIdRecurso() { return idRecurso.get(); }
    public void setIdRecurso(int val) { idRecurso.set(val); }
    public IntegerProperty idRecursoProperty() { return idRecurso; }

    // --- idReservaLocal ---
    public int getIdReservaLocal() { return idReservaLocal.get(); }
    public void setIdReservaLocal(int val) { idReservaLocal.set(val); }
    public IntegerProperty idReservaLocalProperty() { return idReservaLocal; }

    // --- idUsuario ---
    public int getIdUsuario() { return idUsuario.get(); }
    public void setIdUsuario(int val) { idUsuario.set(val); }
    public IntegerProperty idUsuarioProperty() { return idUsuario; }

    // --- fecha ---
    public String getFecha() { return fecha.get(); }
    public void setFecha(String val) { fecha.set(val); }
    public StringProperty fechaProperty() { return fecha; }

    // --- horaInicio ---
    public String getHoraInicio() { return horaInicio.get(); }
    public void setHoraInicio(String val) { horaInicio.set(val); }
    public StringProperty horaInicioProperty() { return horaInicio; }

    // --- horaFin ---
    public String getHoraFin() { return horaFin.get(); }
    public void setHoraFin(String val) { horaFin.set(val); }
    public StringProperty horaFinProperty() { return horaFin; }

    // --- coste ---
    public double getCoste() { return coste.get(); }
    public void setCoste(double val) { coste.set(val); }
    public DoubleProperty costeProperty() { return coste; }

    // --- numeroPlazas ---
    public int getNumeroPlazas() { return numeroPlazas.get(); }
    public void setNumeroPlazas(int val) { numeroPlazas.set(val); }
    public IntegerProperty numeroPlazasProperty() { return numeroPlazas; }

    // --- motivo ---
    public String getMotivo() { return motivo.get(); }
    public void setMotivo(String val) { motivo.set(val); }
    public StringProperty motivoProperty() { return motivo; }

    // --- observaciones ---
    public String getObservaciones() { return observaciones.get(); }
    public void setObservaciones(String val) { observaciones.set(val); }
    public StringProperty observacionesProperty() { return observaciones; }

    // --- nombreRecurso (Solo lectura, viene del JOIN) ---
    public String getNombreRecurso() { return nombreRecurso.get(); }
    public StringProperty nombreRecursoProperty() { return nombreRecurso; }

    // --- nombreUsuario (Solo lectura, viene del JOIN) ---
    public String getNombreUsuario() { return nombreUsuario.get(); }
    public StringProperty nombreUsuarioProperty() { return nombreUsuario; }
}