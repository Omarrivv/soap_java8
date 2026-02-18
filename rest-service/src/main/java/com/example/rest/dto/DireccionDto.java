package com.example.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * DTO para dirección
 */
@Schema(description = "Dirección de una persona")
public class DireccionDto {

    @NotBlank(message = "La calle es requerida")
    @Size(min = 2, max = 100, message = "La calle debe tener entre 2 y 100 caracteres")
    @Schema(description = "Nombre de la calle", example = "Gran Vía", required = true)
    private String calle;

    @NotBlank(message = "El número es requerido")
    @Size(min = 1, max = 10, message = "El número debe tener entre 1 y 10 caracteres")
    @Schema(description = "Número de la dirección", example = "123", required = true)
    private String numero;

    @NotBlank(message = "La ciudad es requerida")
    @Size(min = 2, max = 50, message = "La ciudad debe tener entre 2 y 50 caracteres")
    @Schema(description = "Ciudad", example = "Madrid", required = true)
    private String ciudad;

    @Pattern(regexp = "^[0-9]{5}$", message = "El código postal debe tener 5 dígitos")
    @Schema(description = "Código postal", example = "28013")
    private String codigoPostal;

    @Size(min = 2, max = 50, message = "El país debe tener entre 2 y 50 caracteres")
    @Schema(description = "País", example = "España")
    private String pais = "España";

    // Constructores
    public DireccionDto() {}

    public DireccionDto(String calle, String numero, String ciudad, String codigoPostal) {
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.pais = "España";
    }

    public DireccionDto(String calle, String numero, String ciudad, String codigoPostal, String pais) {
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.pais = pais;
    }

    // Getters y Setters
    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCodigoPostal() {
        return codigoPostal;
    }

    public void setCodigoPostal(String codigoPostal) {
        this.codigoPostal = codigoPostal;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
}