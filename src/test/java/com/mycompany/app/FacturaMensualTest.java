package com.mycompany.app;

// Importo JUnit
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class FacturaMensualTest {
    @Test
    public void testFacturaConPlanHogar(){
        // Arrange
        Plan hogar = new PlanHogar(500.0);
        Cliente cliente = new Cliente(hogar, 0);
        FacturaMensual factura = new FacturaMensual(cliente);

        // Act
        double resultado = factura.getMontoTotal();

        // Assert
        assertEquals(500.0, resultado,0.01);
    }

    @Test
    public void testFacturaConPlanComercio(){
        // Arrange
        Plan comercio = new PlanComercio(1000.0, 500);
        Cliente cliente = new Cliente(comercio, 4);
        FacturaMensual factura = new FacturaMensual(cliente);

        // Act
        double resultado = factura.getMontoTotal();

        // Assert
        assertEquals(3000.0, resultado,0.01);
    }

    @Test
    public void testFacturacionConPlanCorporativo(){
        // Arrange
        Plan corporativo = new PlanCorporativo(5000, 50);
        Cliente cliente = new Cliente(corporativo, 10);
        FacturaMensual factura = new FacturaMensual(cliente);

        // Act
        double resultado = factura.getMontoTotal();

        // Assert
        assertEquals(2500.0, resultado,0.01);
    }
}
