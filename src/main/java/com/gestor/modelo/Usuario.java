package com.gestor.modelo;

public class Usuario {
    private int id;
    private String nombre;
    
    public Usuario(int id, String nombre){
        this.id = id;
        this.nombre = nombre;
    }

    public void setId(int id){
        this.id = id;
    }

    public int getId(){
        return id;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public String getNombre(){
        return nombre;
    }

    @Override
    public String toString() {
        return id + " - " + nombre;
    }
}
