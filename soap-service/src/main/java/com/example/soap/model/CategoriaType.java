package com.example.soap.model;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

/**
 * Enumeración para las categorías de persona
 */
@XmlType(name = "CategoriaType")
@XmlEnum
public enum CategoriaType {

    @XmlEnumValue("ESTUDIANTE")
    ESTUDIANTE("estudiante"),

    @XmlEnumValue("EMPLEADO")
    EMPLEADO("empleado"),

    @XmlEnumValue("JUBILADO")
    JUBILADO("jubilado"),

    @XmlEnumValue("DESEMPLEADO")
    DESEMPLEADO("desempleado"),

    @XmlEnumValue("AUTONOMO")
    AUTONOMO("autonomo");

    private final String value;

    CategoriaType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static CategoriaType fromValue(String value) {
        for (CategoriaType categoria : CategoriaType.values()) {
            if (categoria.value.equals(value)) {
                return categoria;
            }
        }
        throw new IllegalArgumentException("Categoría no válida: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}