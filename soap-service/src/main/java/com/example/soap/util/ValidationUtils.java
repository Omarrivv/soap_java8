package com.example.soap.util;

import com.example.soap.model.Direccion;
import com.example.soap.service.PersonaServiceException;

import java.util.regex.Pattern;

/**
 * Utilidades para validación de datos
 */
public class ValidationUtils {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"
    );

    private static final Pattern PHONE_PATTERN = Pattern.compile(
        "^\\+?[0-9\\s\\-\\(\\)]{7,15}$"
    );

    private static final Pattern POSTAL_CODE_PATTERN = Pattern.compile(
        "^[0-9]{5}$"
    );

    /**
     * Validar si una cadena no es nula ni vacía
     */
    public boolean isValidString(String value) {
        return value != null && !value.trim().isEmpty();
    }

    /**
     * Validar formato de email
     */
    public boolean isValidEmail(String email) {
        if (!isValidString(email)) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email.trim()).matches();
    }

    /**
     * Validar formato de teléfono
     */
    public boolean isValidPhoneNumber(String phone) {
        if (!isValidString(phone)) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone.trim()).matches();
    }

    /**
     * Validar código postal español
     */
    public boolean isValidPostalCode(String postalCode) {
        if (!isValidString(postalCode)) {
            return false;
        }
        return POSTAL_CODE_PATTERN.matcher(postalCode.trim()).matches();
    }

    /**
     * Validar dirección completa
     */
    public void validarDireccion(Direccion direccion) throws PersonaServiceException {
        if (direccion == null) {
            return; // La dirección es opcional
        }

        if (!isValidString(direccion.getCalle())) {
            throw new PersonaServiceException(
                PersonaServiceException.Codigos.ERROR_VALIDACION,
                "La calle de la dirección es requerida"
            );
        }

        if (!isValidString(direccion.getNumero())) {
            throw new PersonaServiceException(
                PersonaServiceException.Codigos.ERROR_VALIDACION,
                "El número de la dirección es requerido"
            );
        }

        if (!isValidString(direccion.getCiudad())) {
            throw new PersonaServiceException(
                PersonaServiceException.Codigos.ERROR_VALIDACION,
                "La ciudad de la dirección es requerida"
            );
        }

        if (direccion.getCodigoPostal() != null && 
            !direccion.getCodigoPostal().isEmpty() && 
            !isValidPostalCode(direccion.getCodigoPostal())) {
            throw new PersonaServiceException(
                PersonaServiceException.Codigos.ERROR_VALIDACION,
                "El código postal debe tener 5 dígitos",
                "Código postal: " + direccion.getCodigoPostal()
            );
        }
    }

    /**
     * Sanitizar cadena de texto
     */
    public String sanitizeString(String input) {
        if (input == null) {
            return null;
        }
        return input.trim().replaceAll("\\s+", " ");
    }

    /**
     * Validar rango de edad
     */
    public boolean isValidAge(int age) {
        return age >= 0 && age <= 120;
    }

    /**
     * Normalizar email (convertir a minúsculas)
     */
    public String normalizeEmail(String email) {
        if (!isValidString(email)) {
            return email;
        }
        return email.trim().toLowerCase();
    }
}