package com.digitechfp.dam.pmpdp.p004.agenda.crud.model.domain;

public class Tarea {

    private int id;
    private String nombreTarea;
    private String fechaHora;

    public Tarea()
    {

    }

    public Tarea(int id, String nombreTarea, String fechaHora) {
        this.id = id;
        this.nombreTarea = nombreTarea;
        this.fechaHora = fechaHora;
    }

    public Tarea(String nombreTarea, String fechaHora) {
        this.nombreTarea = nombreTarea;
        this.fechaHora = fechaHora;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreTarea() {
        return nombreTarea;
    }

    public void setNombreTarea(String nombreTarea) {
        this.nombreTarea = nombreTarea;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }
}
