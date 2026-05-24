package com.maisonpapas.botpedidos.model;

public enum MenuItem {

    C1("Papas Clásicas Pequeñas", 8000),
    C2("Papas Clásicas Grandes", 12000),

    // Especiales
    E1("Especial Pollo Desmechado", 15000),
    E2("Especial Carne Desmechada", 16000),
    E3("Especial Mixta", 16500),
    E4("Especial Chicharrón", 17000),
    E5("Especial Tocineta", 16000),

    // Alitas BBQ
    A1("6 Alitas BBQ", 16000),
    A2("8 Alitas BBQ", 19000);

    private final String descripcion;
    private final int precio;

    MenuItem(String descripcion, int precio) {
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public String getDescripcion() { return descripcion; }
    public int getPrecio() { return precio; }
}
