package com.adrian.CRUDReservas.model;

import javafx.beans.property.*;

public class Recurso {
    private final IntegerProperty idRecurso;
    private final StringProperty nombre;
    private final StringProperty descripcion;
    private final StringProperty ubicacion;
    private final IntegerProperty capacidad;

    // Constructor para cuando creamos un objeto desde la BD
    public Recurso(int idRecurso, String nombre, String descripcion, String ubicacion, int capacidad) {
        this.idRecurso = new SimpleIntegerProperty(idRecurso);
        this.nombre = new SimpleStringProperty(nombre);
        this.descripcion = new SimpleStringProperty(descripcion);
        this.ubicacion = new SimpleStringProperty(ubicacion);
        this.capacidad = new SimpleIntegerProperty(capacidad);
    }

    // Métodos Property (Necesarios para que la TableView de JavaFX funcione)
    public IntegerProperty idRecursoProperty() { return idRecurso; }
    public StringProperty nombreProperty() { return nombre; }
    public StringProperty descripcionProperty() { return descripcion; }
    public StringProperty ubicacionProperty() { return ubicacion; }
    public IntegerProperty capacidadProperty() { return capacidad; }

    // Getters normales (para el SQL)
    public int getIdRecurso() { return idRecurso.get(); }
    public String getNombre() { return nombre.get(); }
    public String getDescripcion() { return descripcion.get(); }
    public String getUbicacion() { return ubicacion.get(); }
    public int getCapacidad() { return capacidad.get(); }
}