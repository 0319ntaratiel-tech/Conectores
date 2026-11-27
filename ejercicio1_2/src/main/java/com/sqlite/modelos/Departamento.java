package com.sqlite.modelos;

public class Departamento {
    // ATRIBUTOS
    private int id_depar;
    private String nombre;
    private String ubicacion;

    // CONSTRUCTOR
    public Departamento(int id_depar, String nombre, String ubicacion) {
        this.id_depar = id_depar;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    // METODOS
    public int getId_depar() {
        return id_depar;
    }

    public void setId_depar(int id_depar) {
        this.id_depar = id_depar;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return "Departamento [id_depar=" + id_depar + ", nombre=" + nombre + ", ubicacion=" + ubicacion + "]";
    }

    
    


}


