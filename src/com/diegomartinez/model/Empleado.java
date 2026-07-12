package com.diegomartinez.model;

public abstract class Empleado {
    protected String nombres;
    protected String apellidos;
    
    public Empleado () {
        
    }
    
    public Empleado(String nombres, String apellidos) {
        this.nombres = nombres;
        this.apellidos = apellidos;
    }
    
    public abstract double calcularSueldo();
    public abstract String presentacionEmpleado();

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApelidos() {
        return apellidos;
    }

    public void setApelidos(String apelidos) {
        this.apellidos = apelidos;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    
}
