package com.dao.model;

import java.sql.Date;

public class Venta {

    //atributos
    private int idVenta;
    private Date fecha;
    private double precioTotal;
    private int idCli;
    private int idVideojuego;


    //constructor

    
    public Venta(int idVenta, Date fecha, double precioTotal, int idCli, int idVideojuego) {
        this.idVenta = idVenta;
        this.fecha = fecha;
        this.precioTotal = precioTotal;
        this.idCli = idCli;
        this.idVideojuego = idVideojuego;
    }


    public Venta() {
    }


    //getter y setter
    public int getIdVenta() {
        return idVenta;
    }


    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }


    public Date getFecha() {
        return fecha;
    }


    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }


    public double getPrecioTotal() {
        return precioTotal;
    }


    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }


    public int getIdCli() {
        return idCli;
    }


    public void setIdCli(int idCli) {
        this.idCli = idCli;
    }


    public int getIdVideojuego() {
        return idVideojuego;
    }


    public void setIdVideojuego(int idVideojuego) {
        this.idVideojuego = idVideojuego;
    }

    //toString
    @Override
    public String toString() {
        return "Venta [idVenta=" + idVenta + ", fecha=" + fecha + ", precioTotal=" + precioTotal + ", idCli=" + idCli
                + ", idVideojuego=" + idVideojuego + "]";
    }


    
}
