package com.mycompany.app;

public class PlanHogar implements Plan {
    // Atributo para la tarifa base. 'private' para que nadie externo lo cambie.
    private double tarifaBase;

    // Constructor: Metodo especial que se llama igual que la clase
    public PlanHogar(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    @Override
    public double calcularTarifaFinal(Cliente cliente) {
        // Los hogares pagan una tarifa base fija.
        return this.tarifaBase;
    }
}
