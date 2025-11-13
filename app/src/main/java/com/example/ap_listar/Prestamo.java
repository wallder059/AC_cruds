package com.example.ap_listar;

public class Prestamo {
    private int id_prestamo;
    private int id_maquinaria;
    private int id_solicitante;
    private String fecha_inicio;
    private String fecha_fin;
    private double monto_total;
    private String estado_prestamo; // Pendiente, En curso, Finalizado

    public Prestamo() {}

    public Prestamo(int id_maquinaria, int id_solicitante, String fecha_inicio, String fecha_fin, double monto_total, String estado_prestamo) {
        this.id_maquinaria = id_maquinaria;
        this.id_solicitante = id_solicitante;
        this.fecha_inicio = fecha_inicio;
        this.fecha_fin = fecha_fin;
        this.monto_total = monto_total;
        this.estado_prestamo = estado_prestamo;
    }

    public Prestamo(int id_prestamo, int id_maquinaria, int id_solicitante, String fecha_inicio, String fecha_fin, double monto_total, String estado_prestamo) {
        this.id_prestamo = id_prestamo;
        this.id_maquinaria = id_maquinaria;
        this.id_solicitante = id_solicitante;
        this.fecha_inicio = fecha_inicio;
        this.fecha_fin = fecha_fin;
        this.monto_total = monto_total;
        this.estado_prestamo = estado_prestamo;
    }

    // Getters y Setters
    public int getId_prestamo() { return id_prestamo; }
    public void setId_prestamo(int id_prestamo) { this.id_prestamo = id_prestamo; }

    public int getId_maquinaria() { return id_maquinaria; }
    public void setId_maquinaria(int id_maquinaria) { this.id_maquinaria = id_maquinaria; }

    public int getId_solicitante() { return id_solicitante; }
    public void setId_solicitante(int id_solicitante) { this.id_solicitante = id_solicitante; }

    public String getFecha_inicio() { return fecha_inicio; }
    public void setFecha_inicio(String fecha_inicio) { this.fecha_inicio = fecha_inicio; }

    public String getFecha_fin() { return fecha_fin; }
    public void setFecha_fin(String fecha_fin) { this.fecha_fin = fecha_fin; }

    public double getMonto_total() { return monto_total; }
    public void setMonto_total(double monto_total) { this.monto_total = monto_total; }

    public String getEstado_prestamo() { return estado_prestamo; }
    public void setEstado_prestamo(String estado_prestamo) { this.estado_prestamo = estado_prestamo; }

    @Override
    public String toString() {
        return "Préstamo #" + id_prestamo + " - " + estado_prestamo;
    }
}

