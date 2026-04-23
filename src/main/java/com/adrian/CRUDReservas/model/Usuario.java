package com.adrian.CRUDReservas.model;

import javafx.beans.property.*;

public class Usuario {
    private final IntegerProperty idUsuario;
    private final StringProperty correo;
    private final StringProperty contraseña;
    private final StringProperty nombreUsuario;
    private final StringProperty fecha;
    private final StringProperty tipoUsuario;
    private final StringProperty telefono;
    private final StringProperty direccion;

    // Constructor Usuario
    public Usuario(int idUsuario, String correo, String contraseña, String nombreUsuario, String fecha, String tipoUsuario, String telefono, String direccion) {
        this.idUsuario = new SimpleIntegerProperty(idUsuario);
        this.correo = new SimpleStringProperty(correo);
        this.contraseña = new SimpleStringProperty(contraseña);
        this.nombreUsuario = new SimpleStringProperty(nombreUsuario);
        this.fecha = new SimpleStringProperty(fecha);
        this.tipoUsuario = new SimpleStringProperty(tipoUsuario);
        this.telefono = new SimpleStringProperty(telefono);
        this.direccion = new SimpleStringProperty(direccion);
    }

    // --- Métodos Property (Para que la TableView funcione) ---
    public IntegerProperty idUsuarioProperty() { return idUsuario; }
    public StringProperty correoProperty() { return correo; }
    public StringProperty contraseñaProperty() { return contraseña; }
    public StringProperty nombreUsuarioProperty() { return nombreUsuario; }
    public StringProperty fechaProperty() { return fecha; }
    public StringProperty tipoUsuarioProperty() { return tipoUsuario; }
    public StringProperty telefonoProperty() { return telefono; }
    public StringProperty direccionProperty() { return direccion; }

    // --- Getters normales (Para el DAO / SQL) ---
    public int getIdUsuario() { return idUsuario.get(); }
    public String getCorreo() { return correo.get(); }
    public String getContraseña() { return contraseña.get(); }
    public String getNombreUsuario() { return nombreUsuario.get(); }
    public String getFecha() { return fecha.get(); }
    public String getTipoUsuario() { return tipoUsuario.get(); }
    public String getTelefono() { return telefono.get(); }
    public String getDireccion() { return direccion.get(); }
}