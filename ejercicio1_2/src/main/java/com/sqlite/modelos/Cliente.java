package com.sqlite.modelos;

public class Cliente {
    //ATRIBUTOS
    private int id_cli;
    private String nombre;
    private String personaContacto;
    private String tlfContacto;
    private String CIF;

    //CONSTRUCTOR
    public Cliente(int id_cli, String nombre, String personaContacto, String tlfContacto, String cIF) {
        this.id_cli = id_cli;
        this.nombre = nombre;
        this.personaContacto = personaContacto;
        this.tlfContacto = tlfContacto;
        CIF = cIF;
    }

    //METODOS
    
    public int getId_cli() {
        return id_cli;
    }

    public void setId_cli(int id_cli) {
        this.id_cli = id_cli;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPersonaContacto() {
        return personaContacto;
    }

    public void setPersonaContacto(String personaContacto) {
        this.personaContacto = personaContacto;
    }

    public String getTlfContacto() {
        return tlfContacto;
    }

    public void setTlfContacto(String tlfContacto) {
        this.tlfContacto = tlfContacto;
    }

    public String getCIF() {
        return CIF;
    }

    public void setCIF(String cIF) {
        CIF = cIF;
    }

    @Override
    public String toString() {
        return "Cliente [id_cli=" + id_cli + ", nombre=" + nombre + ", personaContacto=" + personaContacto
                + ", tlfContacto=" + tlfContacto + ", CIF=" + CIF + "]";
    }

    


    

}
