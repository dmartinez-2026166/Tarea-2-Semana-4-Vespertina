package com.diegomartinez.model;

public class Comisionista extends Empleado {

    private double ventasTotales;
    private double porcentajeComision;

    public Comisionista() {
        super();
    }

    public Comisionista(String nombres, String apellidos, double ventasTotales, double porcentajeComision) {
        super(nombres, apellidos);
        this.ventasTotales = ventasTotales;
        this.porcentajeComision = porcentajeComision;
    }

    @Override
    public double calcularSueldo() {
        return ventasTotales * (porcentajeComision / 100.0);
    }

    @Override
    public String presentacionEmpleado() {
        return "Comisionista: " + nombres + " " + apellidos + " - Comisión: " + porcentajeComision + "% de $" + ventasTotales;
    }

    @Override
    public String toString() {
        return "Comisionista";
    }

    public double getVentasTotales() {
        return ventasTotales;
    }

    public void setVentasTotales(double ventasTotales) {
        this.ventasTotales = ventasTotales;
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    public void setPorcentajeComision(double porcentajeComision) {
        this.porcentajeComision = porcentajeComision;
    }
    
    
}
