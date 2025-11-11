package com.example.ap_listar;

public class Rol {
    private int  id;
    private String nombre;
    private String descripcion;

    //constructor vacio
    public Rol() {}

    //constructor con todos los campos de la tabla
    public Rol(int id,String nombre , String descripcion){
        this.id=id;
        this.nombre=nombre;
        this.descripcion=descripcion;
    }
    public Rol(String nombre , String descripcion){

        this.nombre=nombre;
        this.descripcion=descripcion;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getNombre() {
        return nombre;
    }

}
