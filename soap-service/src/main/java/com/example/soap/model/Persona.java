package com.example.soap.model;

import com.example.soap.adapter.LocalDateAdapter;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;
import java.time.LocalDate;

/**
 * Clase modelo para representar una Persona
 */
@XmlRootElement(name = "persona")
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = { "id", "nombre", "apellidos", "edad", "email", "telefono", "direccion", "fechaNacimiento",
        "activo", "categoria" })
public class Persona {

    @XmlElement(required = true)
    private int id;

    @XmlElement(required = true)
    private String nombre;

    @XmlElement(required = true)
    private String apellidos;

    @XmlElement(required = true)
    private int edad;

    @XmlElement(required = true)
    private String email;

    @XmlElement
    private String telefono;

    @XmlElement
    private Direccion direccion;

    @XmlElement(required = true)
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate fechaNacimiento;

    @XmlElement(defaultValue = "true")
    private boolean activo;

    @XmlElement(required = true)
    private CategoriaType categoria;

    // Constructores
    public Persona() {
    }

    public Persona(int id, String nombre, String apellidos, int edad, String email,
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
    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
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

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public CategoriaType getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaType categoria) {
        this.categoria = categoria;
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
}