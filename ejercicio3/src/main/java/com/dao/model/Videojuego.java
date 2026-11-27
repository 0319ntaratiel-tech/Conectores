package com.dao.model;

public class Videojuego {
    //atributos
    private int idVJ;
    private String titulo;
    private String genero;
    private double precio;
    private String plataforma;

    //constructor

    
    public Videojuego(int idVJ, String titulo, String genero, double precio, String plataforma) {
        this.idVJ = idVJ;
        this.titulo = titulo;
        this.genero = genero;
        this.precio = precio;
        this.plataforma = plataforma;
    }

    public Videojuego() {
    }

    //getter and setter
    public int getIdVJ() {
        return idVJ;
    }

    public void setIdVJ(int idVJ) {
        this.idVJ = idVJ;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    //toString
    @Override
    public String toString() {
        return "Videojuego [idVJ=" + idVJ + ", titulo=" + titulo + ", genero=" + genero + ", precio=" + precio
                + ", plataforma=" + plataforma + "]";
    }

    


    
    
    
}
