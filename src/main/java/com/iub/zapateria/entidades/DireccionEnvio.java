/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad DireccionEnvio.
 *
 * @author IUB Software Incorporated
 */
public class DireccionEnvio {

    private int idDireccion;
    private Cliente cliente;
    private String direccion;
    private String ciudad;
    private String departamento;
    private String contacto;

    public DireccionEnvio() {
    }

    public DireccionEnvio(int idDireccion, Cliente cliente, String direccion, String ciudad, String departamento, String contacto) {
        this.idDireccion = idDireccion;
        this.cliente = cliente;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.departamento = departamento;
        this.contacto = contacto;
    }

    public int getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(int idDireccion) {
        this.idDireccion = idDireccion;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    @Override
    public String toString() {
        return direccion + " - " + ciudad;
    }
}
