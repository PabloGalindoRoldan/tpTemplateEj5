package org.example;

public class RemeraImportada extends Remera {
    public RemeraImportada(double precioUnitario) { super(precioUnitario); }

    @Override
    protected double calcularRecargosEspecificos() {
        // 3% recargo + 5% impuesto aduanero = 8% sobre el precio unitario
        return precioUnitario * 0.08;
    }

    @Override
    protected double obtenerPorcentajeBonificacion() { return 0.0; } // No tiene

    @Override
    protected double obtenerMargenComercio() { return 0.25; }
}
