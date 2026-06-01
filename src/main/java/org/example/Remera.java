package org.example;

public abstract class Remera {
    protected double precioUnitario;

    public Remera(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    // Template Method
    public final double calcularPrecioVenta() {
        double precioConRecargos = precioUnitario + calcularRecargosEspecificos();
        double precioConBonificacion = precioConRecargos + (precioConRecargos * obtenerPorcentajeBonificacion());
        return precioConBonificacion + (precioConBonificacion * obtenerMargenComercio());
    }

    protected abstract double calcularRecargosEspecificos();
    protected abstract double obtenerPorcentajeBonificacion();
    protected abstract double obtenerMargenComercio();
}