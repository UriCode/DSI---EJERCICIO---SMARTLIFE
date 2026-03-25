package com.mycompany.app;

// Esta version es totalmente funcional, pero calcula el valor de la factura todo el tiempo
// Si una factura vale 500 en enero y aumenta en marzo, si un cliente consultara su factura 
// de enero veria el valor actualizado
// public class FacturaMensual {
//     private Cliente cliente;

//     public FacturaMensual(Cliente cliente) {
//         this.cliente = cliente;
//     }

//     public double calcularMonto() {
//         return this.cliente.getPlan().calcularTarifaFinal(this.cliente);
//     }
// }

public class FacturaMensual {
    private Cliente cliente;
    private double montoTotal;

    public FacturaMensual(Cliente cliente) {
        this.cliente = cliente;
        // El monto se calcula al crear la factura y no cada vez que se llama a calcularMonto
        // Si un cliente paga en un mes un valor que luego aumenta, no modifica las facturas anteriores
        this.montoTotal = this.cliente.getPlan().calcularTarifaFinal(this.cliente);
    }

    // Ahora solo devolvemos el valor sin recalcular
    public double getMontoTotal() {
        return this.montoTotal;
    }
}
