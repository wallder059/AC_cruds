package com.example.ap_listar;

public class Productor {
    private int id_productor;
    private String nombre;
    private String apellido;
    private String ci;
    private String telefono;
    private String direccion;
    private String tipo_productor; // "prestador" o "solicitante"

    public Productor() {}

    public Productor(String nombre, String apellido, String ci, String telefono, String direccion, String tipo_productor) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.ci = ci;
        this.telefono = telefono;
        this.direccion = direccion;
        this.tipo_productor = tipo_productor;
    }

    public Productor(int id_productor, String nombre, String apellido, String ci, String telefono, String direccion, String tipo_productor) {
        this.id_productor = id_productor;
        this.nombre = nombre;
        this.apellido = apellido;
        this.ci = ci;
        this.telefono = telefono;
        this.direccion = direccion;
        this.tipo_productor = tipo_productor;
    }

    // Getters y Setters
    public int getId_productor() { return id_productor; }
    public void setId_productor(int id_productor) { this.id_productor = id_productor; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCi() { return ci; }
    public void setCi(String ci) { this.ci = ci; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTipo_productor() { return tipo_productor; }
    public void setTipo_productor(String tipo_productor) { this.tipo_productor = tipo_productor; }

    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + ci + ")";
    }
}

