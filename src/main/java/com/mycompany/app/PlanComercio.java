package com.mycompany.app;

public class PlanComercio implements Plan {
    // Los comercios pagan una tarifa base más un adicional por cada dispositivo conectado.
    private double tarifaBase;
    private double adicionalPorDispositivo;

    public PlanComercio(double tarifaBase, double adicionalPorDispositivo) {
        this.tarifaBase = tarifaBase;
        this.adicionalPorDispositivo = adicionalPorDispositivo;
    }

    @Override
    public double calcularTarifaFinal(Cliente cliente) {
        int dispositivos = cliente.getDispositivos();
        return this.tarifaBase + (this.adicionalPorDispositivo * dispositivos);
    }
}