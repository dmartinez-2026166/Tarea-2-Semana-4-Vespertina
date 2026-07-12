package com.diegomartinez.model;

public class PorHoras extends Empleado {

    private double costoHora;
    private int horasTrabajadas;

    public PorHoras() {
        super();
    }

    public PorHoras(String nombres, String apellidos, double costoHora, int horasTrabajadas) {
        super(nombres, apellidos);
        this.costoHora = costoHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    @Override
    public double calcularSueldo() {
        return costoHora * horasTrabajadas;
    }

    @Override
    public String presentacionEmpleado() {
        return "Por Horas: " + nombres + " " + apellidos + " - Horas: " + horasTrabajadas + " ($" + costoHora + "/h)";
    }

    @Override
    public String toString() {
        return "Empleado Por Horas";
    }

    public double getCostoHora() {
        return costoHora;
    }

    public void setCostoHora(double costoHora) {
        this.costoHora = costoHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }
    
    
}
