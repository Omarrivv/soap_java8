package com.example.xml.generated;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlEnumValue;
import javax.xml.bind.annotation.XmlType;

/**
 * Clase Java para PaisType.
 * 
 * El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <pre>
 * &lt;simpleType name="PaisType"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="España"/&gt;
 *     &lt;enumeration value="Portugal"/&gt;
 *     &lt;enumeration value="Francia"/&gt;
 *     &lt;enumeration value="Italia"/&gt;
 *     &lt;enumeration value="Alemania"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 */
@XmlType(name = "PaisType")
@XmlEnum
public enum PaisType {

    @XmlEnumValue("España")
    ESPAÑA("España"),
    @XmlEnumValue("Portugal")
    PORTUGAL("Portugal"),
    @XmlEnumValue("Francia")
    FRANCIA("Francia"),
    @XmlEnumValue("Italia")
    ITALIA("Italia"),
    @XmlEnumValue("Alemania")
    ALEMANIA("Alemania");
    
    private final String value;

    PaisType(String v) {
        value = v;
    }

    public String value() {
        return value;
    }

    public static PaisType fromValue(String v) {
        for (PaisType c: PaisType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }
}