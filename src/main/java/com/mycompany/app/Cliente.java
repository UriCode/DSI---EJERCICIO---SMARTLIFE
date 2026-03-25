package com.mycompany.app;

public class Cliente {
    // Un cliente tiene un plan asociado.
    private Plan plan;

    // Un cliente puede tener registrados varios dispositivos
    private int dispositivos;

    public Cliente(Plan plan, int dispositivos) {
        this.plan = plan;
        this.dispositivos = dispositivos;
    }

    public Plan getPlan() {
        return this.plan;
    }

    public int getDispositivos() {
        return this.dispositivos;
    }
}
