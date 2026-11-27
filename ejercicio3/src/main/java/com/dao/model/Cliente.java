package com.dao.model;

public class Cliente {

    //atributos
    private int id;
    private String nombre;
    private String telefono;
    private String DNI;
    
    //constructor
    public Cliente() {
    }

    public Cliente(int id, String nombre, String telefono, String dNI) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        DNI = dNI;
    }

    //getter and setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String dNI) {
        DNI = dNI;
    }

    //metodo string
    @Override
    public String toString() {
        return "Cliente [id=" + id + ", nombre=" + nombre + ", telefono=" + telefono + ", DNI=" + DNI + "]";
    }

    
    
    
    
}
