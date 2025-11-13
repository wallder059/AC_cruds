package com.example.ap_listar;

public class Maquinaria {
    private int id_maquinaria;
    private String nombre_maquinaria;
    private String marca;
    private String modelo;
    private int año;
    private String estado; // Disponible, en mantenimiento, alquilada, etc.
    private double precio_por_dia;
    private int id_productor_propietario;

    public Maquinaria() {}

    public Maquinaria(String nombre_maquinaria, String marca, String modelo, int año, String estado, double precio_por_dia, int id_productor_propietario) {
        this.nombre_maquinaria = nombre_maquinaria;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.estado = estado;
        this.precio_por_dia = precio_por_dia;
        this.id_productor_propietario = id_productor_propietario;
    }

    public Maquinaria(int id_maquinaria, String nombre_maquinaria, String marca, String modelo, int año, String estado, double precio_por_dia, int id_productor_propietario) {
        this.id_maquinaria = id_maquinaria;
        this.nombre_maquinaria = nombre_maquinaria;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.estado = estado;
        this.precio_por_dia = precio_por_dia;
        this.id_productor_propietario = id_productor_propietario;
    }

    // Getters y Setters
    public int getId_maquinaria() { return id_maquinaria; }
    public void setId_maquinaria(int id_maquinaria) { this.id_maquinaria = id_maquinaria; }

    public String getNombre_maquinaria() { return nombre_maquinaria; }
    public void setNombre_maquinaria(String nombre_maquinaria) { this.nombre_maquinaria = nombre_maquinaria; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAño() { return año; }
    public void setAño(int año) { this.año = año; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public double getPrecio_por_dia() { return precio_por_dia; }
    public void setPrecio_por_dia(double precio_por_dia) { this.precio_por_dia = precio_por_dia; }

    public int getId_productor_propietario() { return id_productor_propietario; }
    public void setId_productor_propietario(int id_productor_propietario) { this.id_productor_propietario = id_productor_propietario; }

    @Override
    public String toString() {
        return nombre_maquinaria + " - " + marca + " " + modelo + " (" + año + ")";
    }
}

