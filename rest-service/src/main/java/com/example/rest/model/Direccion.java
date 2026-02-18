package com.example.rest.model;

/**
 * Modelo de dominio para dirección
 */
public class Direccion {

    private String calle;
    private String numero;
    private String ciudad;
    private String codigoPostal;
    private String pais;

    // Constructores
    public Direccion() {}

    public Direccion(String calle, String numero, String ciudad, String codigoPostal) {
        this.calle = calle;
        this.numero = numero;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
        this.pais = "España";
    }

    public Direccion(String calle, String numero, String ciudad, String codigoPostal, String pais) {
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

    @Override
    public String toString() {
        return "Direccion{" +
                "calle='" + calle + '\'' +
                ", numero='" + numero + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", codigoPostal='" + codigoPostal + '\'' +
                ", pais='" + pais + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Direccion direccion = (Direccion) o;

        if (!calle.equals(direccion.calle)) return false;
        if (!numero.equals(direccion.numero)) return false;
        if (!ciudad.equals(direccion.ciudad)) return false;
        if (codigoPostal != null ? !codigoPostal.equals(direccion.codigoPostal) : direccion.codigoPostal != null) return false;
        return pais != null ? pais.equals(direccion.pais) : direccion.pais == null;
    }

    @Override
    public int hashCode() {
        int result = calle.hashCode();
        result = 31 * result + numero.hashCode();
        result = 31 * result + ciudad.hashCode();
        result = 31 * result + (codigoPostal != null ? codigoPostal.hashCode() : 0);
        result = 31 * result + (pais != null ? pais.hashCode() : 0);
        return result;
    }
}