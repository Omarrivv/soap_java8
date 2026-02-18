package com.example.soap.adapter;

import javax.xml.bind.annotation.adapters.XmlAdapter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Adaptador JAXB para serializar/deserializar LocalDate a/desde XML
 * Convierte LocalDate a String en formato ISO-8601 (yyyy-MM-dd)
 */
public class LocalDateAdapter extends XmlAdapter<String, LocalDate> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    /**
     * Convierte LocalDate a String para serialización XML
     * 
     * @param localDate fecha a convertir
     * @return fecha en formato String (yyyy-MM-dd) o null si la entrada es null
     */
    @Override
    public String marshal(LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return localDate.format(FORMATTER);
    }

    /**
     * Convierte String a LocalDate para deserialización XML
     * 
     * @param dateString fecha en formato String (yyyy-MM-dd)
     * @return LocalDate parseado o null si la entrada es null
     */
    @Override
    public LocalDate unmarshal(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null;
        }
        return LocalDate.parse(dateString, FORMATTER);
    }
}
