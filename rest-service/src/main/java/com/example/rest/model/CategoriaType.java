package com.example.rest.model;

/**
 * Enumeración para las categorías de persona
 */
public enum CategoriaType {

    ESTUDIANTE("estudiante"),
    EMPLEADO("empleado"),
    JUBILADO("jubilado"),   
    DESEMPLEADO("desempleado"),
    AUTONOMO("autonomo");

    private final String value;

    CategoriaType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static CategoriaType fromValue(String value) {
        if (value == null) {
            throw new IllegalArgumentException("El valor de la categoría no puede ser nulo");
        }
        
        for (CategoriaType categoria : CategoriaType.values()) {
            if (categoria.value.equalsIgnoreCase(value.trim())) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Categoría no válida: " + value + 
            ". Valores válidos: estudiante, empleado, jubilado, desempleado, autonomo");
    }

    @Override
    public String toString() {
        return value;
    }
}