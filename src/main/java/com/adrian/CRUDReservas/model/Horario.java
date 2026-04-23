package com.adrian.CRUDReservas.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Horario {
    private final IntegerProperty idHorario; // Corregido el nombre para que sea idHorario
    private final StringProperty diaSemana;
    private final StringProperty horaInicio;
    private final StringProperty horaFin;

    // Constructor
    public Horario(int idHorario, String diaSemana, String horaInicio, String horaFin) {
        this.idHorario = new SimpleIntegerProperty(idHorario);
        this.diaSemana = new SimpleStringProperty(diaSemana);
        this.horaInicio = new SimpleStringProperty(horaInicio);
        this.horaFin = new SimpleStringProperty(horaFin);
    }

    // Métodos Property (Para TableView)
    public IntegerProperty idHorarioProperty() { return idHorario; }
    public StringProperty diaSemanaProperty() { return diaSemana; }
    public StringProperty horaInicioProperty() { return horaInicio; }
    public StringProperty horaFinProperty() { return horaFin; }

    // Getters normales (Corregidos para que el DAO no se vuelva loco)
    public int getIdHorario() { return idHorario.get(); }
    public String getDiaSemana() { return diaSemana.get(); }
    public String getHoraInicio() { return horaInicio.get(); }
    public String getHoraFin() { return horaFin.get(); }
}