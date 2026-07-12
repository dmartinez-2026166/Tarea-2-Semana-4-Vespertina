package com.diegomartinez.model;

public class Asalariado extends Empleado {

    private double sueldoMensual;

    public Asalariado() {
        super();
    }

    public Asalariado(String nombres, String apellidos, double sueldoMensual) {
        super(nombres, apellidos);
        this.sueldoMensual = sueldoMensual;
    }

    @Override
    public double calcularSueldo() {
        return sueldoMensual;
    }

    @Override
    public String presentacionEmpleado() {
        return "Asalariado: " + nombres + " " + apellidos + " - Sueldo Fijo: $" + sueldoMensual;
    }

    @Override
    public String toString() {
        return "Asalariado";
    }

    public double getSueldoMensual() {
        return sueldoMensual;
    }

    public void setSueldoMensual(double sueldoMensual) {
        this.sueldoMensual = sueldoMensual;
    }
    
    
}
