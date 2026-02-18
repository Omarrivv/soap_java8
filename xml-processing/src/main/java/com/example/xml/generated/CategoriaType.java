//
// Este archivo ha sido generado por Eclipse Implementation of JAXB v3.0.2
// Visite https://eclipse-ee4j.github.io/jaxb-ri
// Todas las modificaciones realizadas en este archivo se perderán si se vuelve a compilar el esquema de origen. 
// Generado el: 2026.02.09 a las 04:50:55 PM PET
//


package com.example.xml.generated;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para CategoriaType.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <pre>
 * &lt;simpleType name="CategoriaType"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="empleado"/&gt;
 *     &lt;enumeration value="estudiante"/&gt;
 *     &lt;enumeration value="autonomo"/&gt;
 *     &lt;enumeration value="jubilado"/&gt;
 *     &lt;enumeration value="desempleado"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "CategoriaType")
@XmlEnum
public enum CategoriaType {

    @XmlEnumValue("empleado")
    EMPLEADO("empleado"),
    @XmlEnumValue("estudiante")
    ESTUDIANTE("estudiante"),
    @XmlEnumValue("autonomo")
    AUTONOMO("autonomo"),
    @XmlEnumValue("jubilado")
    JUBILADO("jubilado"),
    @XmlEnumValue("desempleado")
    DESEMPLEADO("desempleado");
    private final String value;

    CategoriaType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static CategoriaType fromValue(String v) {
        for (CategoriaType c: CategoriaType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}
