package com.example.rest.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Modelo de dominio para Persona
 */
public class Persona {

    private Integer id;
    private String nombre;
    private String apellidos;
    private Integer edad;
    private String email;
    private String telefono;
    private Direccion direccion;
    private LocalDate fechaNacimiento;
    private Boolean activo;
    private CategoriaType categoria;

    // Constructores
    public Persona() {}

    public Persona(Integer id, String nombre, String apellidos, Integer edad, String email, 
                   LocalDate fechaNacimiento, CategoriaType categoria) {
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

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Boolean isActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public CategoriaType getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaType categoria) {
        this.categoria = categoria;
    }

    // Métodos de utilidad
    public String getNombreCompleto() {
        return nombre + " " + apellidos;
    }

    public boolean isAdult() {
        return edad != null && edad >= 18;
    }

    public boolean isMinor() {
        return edad != null && edad < 18;
    }

    public boolean isSenior() {
        return edad != null && edad >= 65;
    }

    @Override
    public String toString() {
        return "Persona{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", edad=" + edad +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion=" + direccion +
                ", fechaNacimiento=" + fechaNacimiento +
                ", activo=" + activo +
                ", categoria=" + categoria +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Persona persona = (Persona) o;

        if (!Objects.equals(id, persona.id)) return false;
        if (!Objects.equals(email, persona.email)) return false;
        return Objects.equals(fechaNacimiento, persona.fechaNacimiento);
    }

    @Override
    public int hashCode() {
        int result = id != null ? id.hashCode() : 0;
        result = 31 * result + (email != null ? email.hashCode() : 0);
        result = 31 * result + (fechaNacimiento != null ? fechaNacimiento.hashCode() : 0);
        return result;
    }

    /**
     * Validar datos básicos de la persona
     */
    public void validate() {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es requerido");
        }
        if (apellidos == null || apellidos.trim().isEmpty()) {
            throw new IllegalArgumentException("Los apellidos son requeridos");
        }
        if (edad == null || edad < 0 || edad > 120) {
            throw new IllegalArgumentException("La edad debe estar entre 0 y 120 años");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("El email debe tener un formato válido");
        }
        if (fechaNacimiento == null) {
            throw new IllegalArgumentException("La fecha de nacimiento es requerida");
        }
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría es requerida");
        }
    }
}