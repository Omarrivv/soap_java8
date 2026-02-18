package com.example.rest.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.*;
import java.time.LocalDate;

/**
 * DTO para actualizar una persona existente
 */
@Schema(description = "Datos para actualizar una persona existente")
public class UpdatePersonaRequest {

    @NotNull(message = "El ID es requerido para actualización")
    @Min(value = 1, message = "El ID debe ser mayor que 0")
    @Schema(description = "ID de la persona a actualizar", example = "1", required = true)
    private Integer id;

    @NotBlank(message = "El nombre es requerido")
    @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
    @Schema(description = "Nombre de la persona", example = "Juan", required = true)
    private String nombre;

    @NotBlank(message = "Los apellidos son requeridos")
    @Size(min = 2, max = 100, message = "Los apellidos deben tener entre 2 y 100 caracteres")
    @Schema(description = "Apellidos de la persona", example = "García López", required = true)
    private String apellidos;

    @NotNull(message = "La edad es requerida")
    @Min(value = 0, message = "La edad no puede ser negativa")
    @Max(value = 120, message = "La edad no puede ser mayor a 120")
    @Schema(description = "Edad de la persona", example = "30", required = true)
    private Integer edad;

    @NotBlank(message = "El email es requerido")
    @Email(message = "El email debe tener un formato válido")
    @Schema(description = "Email de la persona", example = "juan.garcia@example.com", required = true)
    private String email;

    @Pattern(regexp = "^\\+?[0-9\\s\\-\\(\\)]{7,15}$", message = "Formato de teléfono inválido")
    @Schema(description = "Teléfono de la persona", example = "+34 600 123 456")
    private String telefono;

    @Schema(description = "Dirección de la persona")
    private DireccionDto direccion;

    @NotNull(message = "La fecha de nacimiento es requerida")
    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Schema(description = "Fecha de nacimiento", example = "1994-03-15", required = true)
    private LocalDate fechaNacimiento;

    @NotNull(message = "La categoría es requerida")
    @Schema(description = "Categoría de la persona", example = "empleado", required = true,
            allowableValues = {"estudiante", "empleado", "jubilado", "desempleado", "autonomo"})
    private String categoria;

    @Schema(description = "Si la persona está activa", example = "true")
    private Boolean activo = true;

    // Constructores
    public UpdatePersonaRequest() {}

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