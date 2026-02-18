package com.example.rest.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

/**
 * DTO para la respuesta de una persona
 */
@Schema(description = "Datos de una persona")
public class PersonaResponse {

    @Schema(description = "ID único de la persona", example = "1")
    private Integer id;

    @Schema(description = "Nombre de la persona", example = "Juan")
    private String nombre;

    @Schema(description = "Apellidos de la persona", example = "García López")
    private String apellidos;

    @Schema(description = "Edad de la persona", example = "30")
    private Integer edad;

    @Schema(description = "Email de la persona", example = "juan.garcia@example.com")
    private String email;

    @Schema(description = "Teléfono de la persona", example = "+34 600 123 456")
    private String telefono;

    @Schema(description = "Dirección de la persona")
    private DireccionDto direccion;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Fecha de nacimiento", example = "1994-03-15")
    private LocalDate fechaNacimiento;

    @Schema(description = "Categoría de la persona", example = "empleado")
    private String categoria;

    @Schema(description = "Si la persona está activa", example = "true")
    private Boolean activo;

    // Constructores
    public PersonaResponse() {}

    public PersonaResponse(Integer id, String nombre, String apellidos, Integer edad, String email,
                          LocalDate fechaNacimiento, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.email = email;
        this.fechaNacimiento = fechaNacimiento;
        this.categoria = categoria;
        this.activo = true;
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public DireccionDto getDireccion() {
        return direccion;
    }

    public void setDireccion(DireccionDto direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}