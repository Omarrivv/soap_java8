package com.example.soap.service;

import javax.xml.ws.WebFault;

/**
 * Excepción personalizada para el servicio de personas
 */
@WebFault(name = "PersonaFault", targetNamespace = "http://www.example.com/persona/service")
public class PersonaServiceException extends Exception {

    private String codigoError;
    private String detalle;

    public PersonaServiceException() {
        super();
    }

    public PersonaServiceException(String mensaje) {
        super(mensaje);
        this.codigoError = "GENERIC_ERROR";
    }

    public PersonaServiceException(String codigoError, String mensaje) {
        super(mensaje);
        this.codigoError = codigoError;
    }

    public PersonaServiceException(String codigoError, String mensaje, String detalle) {
        super(mensaje);
        this.codigoError = codigoError;
        this.detalle = detalle;
    }

    public PersonaServiceException(String codigoError, String mensaje, Throwable causa) {
        super(mensaje, causa);
        this.codigoError = codigoError;
        this.detalle = causa.getMessage();
    }

    public String getCodigoError() {
        return codigoError;
    }

    public void setCodigoError(String codigoError) {
        this.codigoError = codigoError;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    // Códigos de error predefinidos
    public static class Codigos {
        public static final String PERSONA_NO_ENCONTRADA = "PERSONA_NOT_FOUND";
        public static final String PERSONA_YA_EXISTE = "PERSONA_ALREADY_EXISTS";
        public static final String DATOS_INVALIDOS = "INVALID_DATA";
        public static final String ERROR_BASE_DATOS = "DATABASE_ERROR";
        public static final String ERROR_VALIDACION = "VALIDATION_ERROR";
    }
}