package com.example.ap_listar;

public class Mantenimiento {
    private int id_mantenimiento;
    private int id_maquinaria;
    private String descripcion_trabajo;
    private String fecha_mantenimiento;
    private double costo;
    private String taller_responsable;

    public Mantenimiento() {}

    public Mantenimiento(int id_maquinaria, String descripcion_trabajo, String fecha_mantenimiento, double costo, String taller_responsable) {
        this.id_maquinaria = id_maquinaria;
        this.descripcion_trabajo = descripcion_trabajo;
        this.fecha_mantenimiento = fecha_mantenimiento;
        this.costo = costo;
        this.taller_responsable = taller_responsable;
    }

    public Mantenimiento(int id_mantenimiento, int id_maquinaria, String descripcion_trabajo, String fecha_mantenimiento, double costo, String taller_responsable) {
        this.id_mantenimiento = id_mantenimiento;
        this.id_maquinaria = id_maquinaria;
        this.descripcion_trabajo = descripcion_trabajo;
        this.fecha_mantenimiento = fecha_mantenimiento;
        this.costo = costo;
        this.taller_responsable = taller_responsable;
    }

    // Getters y Setters
    public int getId_mantenimiento() { return id_mantenimiento; }
    public void setId_mantenimiento(int id_mantenimiento) { this.id_mantenimiento = id_mantenimiento; }

    public int getId_maquinaria() { return id_maquinaria; }
    public void setId_maquinaria(int id_maquinaria) { this.id_maquinaria = id_maquinaria; }

    public String getDescripcion_trabajo() { return descripcion_trabajo; }
    public void setDescripcion_trabajo(String descripcion_trabajo) { this.descripcion_trabajo = descripcion_trabajo; }

    public String getFecha_mantenimiento() { return fecha_mantenimiento; }
    public void setFecha_mantenimiento(String fecha_mantenimiento) { this.fecha_mantenimiento = fecha_mantenimiento; }

    public double getCosto() { return costo; }
    public void setCosto(double costo) { this.costo = costo; }

    public String getTaller_responsable() { return taller_responsable; }
    public void setTaller_responsable(String taller_responsable) { this.taller_responsable = taller_responsable; }

    @Override
    public String toString() {
        return descripcion_trabajo + " - Bs. " + costo + " (" + fecha_mantenimiento + ")";
    }
}

