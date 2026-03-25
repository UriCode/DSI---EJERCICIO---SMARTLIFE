package com.mycompany.app;

public class PlanCorporativo implements Plan {
    // Los clientes corporativos pagan una tarifa personalizada con descuento porcentual.
    private double tarifaPersonalizada;
    private double porcentajeDescuento;

    public PlanCorporativo(double tarifaPersonalizada, double porcentajeDescuento) {
        this.tarifaPersonalizada = tarifaPersonalizada;
        this.porcentajeDescuento = porcentajeDescuento / 100;
    }

    @Override
    public double calcularTarifaFinal(Cliente cliente) {
        return tarifaPersonalizada - (tarifaPersonalizada * this.porcentajeDescuento);
    }
}