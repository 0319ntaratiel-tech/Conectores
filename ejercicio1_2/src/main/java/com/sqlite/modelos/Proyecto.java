package com.sqlite.modelos;

public class Proyecto {
    //ATRIBUTOS
    private int id_proyecto;
    private String nombre;
    private String ubicacion;
    private int id_cliente;

    //CONSTRUCTOR
    public Proyecto(int id_proyecto,String nombre, String ubicacion, int id_cliente) {
        this.id_proyecto=id_proyecto;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.id_cliente = id_cliente;
    }

    //METODOS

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

    public int getCliente() {
        return id_cliente;
    }

    public void setCliente(int cliente) {
        this.id_cliente = cliente;
    }

    public int getId_proyecto() {
        return id_proyecto;
    }

    public void setId_proyecto(int id_proyecto) {
        this.id_proyecto = id_proyecto;
    }

    @Override
    public String toString() {
        return "Proyecto [id_proyecto=" + id_proyecto + ", nombre=" + nombre + ", ubicacion=" + ubicacion
                + ", id_cliente=" + id_cliente + "]";
    }

    
}
