package com.example.ap_listar;

public class Reserva {
    private int id_reserva;
    private int id_maquinaria;
    private int id_productor;
    private String fecha_reserva;
    private String fecha_prevista_inicio;
    private String estado_reserva; // Pendiente, Confirmada, Cancelada

    public Reserva() {}

    public Reserva(int id_maquinaria, int id_productor, String fecha_reserva, String fecha_prevista_inicio, String estado_reserva) {
        this.id_maquinaria = id_maquinaria;
        this.id_productor = id_productor;
        this.fecha_reserva = fecha_reserva;
        this.fecha_prevista_inicio = fecha_prevista_inicio;
        this.estado_reserva = estado_reserva;
    }

    public Reserva(int id_reserva, int id_maquinaria, int id_productor, String fecha_reserva, String fecha_prevista_inicio, String estado_reserva) {
        this.id_reserva = id_reserva;
        this.id_maquinaria = id_maquinaria;
        this.id_productor = id_productor;
        this.fecha_reserva = fecha_reserva;
        this.fecha_prevista_inicio = fecha_prevista_inicio;
        this.estado_reserva = estado_reserva;
    }

    // Getters y Setters
    public int getId_reserva() { return id_reserva; }
    public void setId_reserva(int id_reserva) { this.id_reserva = id_reserva; }

    public int getId_maquinaria() { return id_maquinaria; }
    public void setId_maquinaria(int id_maquinaria) { this.id_maquinaria = id_maquinaria; }

    public int getId_productor() { return id_productor; }
    public void setId_productor(int id_productor) { this.id_productor = id_productor; }

    public String getFecha_reserva() { return fecha_reserva; }
    public void setFecha_reserva(String fecha_reserva) { this.fecha_reserva = fecha_reserva; }

    public String getFecha_prevista_inicio() { return fecha_prevista_inicio; }
    public void setFecha_prevista_inicio(String fecha_prevista_inicio) { this.fecha_prevista_inicio = fecha_prevista_inicio; }

    public String getEstado_reserva() { return estado_reserva; }
    public void setEstado_reserva(String estado_reserva) { this.estado_reserva = estado_reserva; }

    @Override
    public String toString() {
        return "Reserva #" + id_reserva + " - " + estado_reserva + " (" + fecha_prevista_inicio + ")";
    }
}

