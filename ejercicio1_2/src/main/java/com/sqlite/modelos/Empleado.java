package com.sqlite.modelos;

public class Empleado {
    //ATRIBUTOS

    private int id;
    private int id_departamento;
    private int id_proyecto;
    private String nombre;
    private String apellidos;
    private String DNI;
    private double salario;

    //CONSTRUCTOR

    public Empleado(int id,int id_departamento, int id_proyecto, String nombre, String apellidos, String DNI, double salario) {

        this.id=id;
        this.id_departamento = id_departamento;
        this.id_proyecto = id_proyecto;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.DNI = DNI;
        this.salario = salario;
    }

    //METODOS

    public int getId_departamento() {
        return id_departamento;
    }

    public void setId_departamento(int id_departamento) {
        this.id_departamento = id_departamento;
    }

    public int getId_proyecto() {
        return id_proyecto;
    }

    public void setId_proyecto(int id_proyecto) {
        this.id_proyecto = id_proyecto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Empleado [id=" + id + ", id_departamento=" + id_departamento + ", id_proyecto=" + id_proyecto
                + ", nombre=" + nombre + ", apellidos=" + apellidos + ", DNI=" + DNI + ", salario=" + salario + "]";
    }
    

    
}
