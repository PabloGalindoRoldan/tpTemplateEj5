package org.example;

public class RemeraNacional extends Remera {
    public RemeraNacional(double precioUnitario) { super(precioUnitario); }

    @Override
    protected double calcularRecargosEspecificos() {
        // 1.5% costo de transporte
        return precioUnitario * 0.015;
    }

    @Override
    protected double obtenerPorcentajeBonificacion() { return -0.20; } // Bonificación del 20%

    @Override
    protected double obtenerMargenComercio() { return 0.15; }
}
