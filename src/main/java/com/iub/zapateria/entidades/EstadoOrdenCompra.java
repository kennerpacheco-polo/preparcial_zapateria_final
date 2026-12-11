/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad EstadoOrdenCompra.
 *
 * @author IUB Software Incorporated
 */
public class EstadoOrdenCompra {

    private int idEstadoOrdenCompra;
    private String nombre;

    public EstadoOrdenCompra() {
    }

    public EstadoOrdenCompra(int idEstadoOrdenCompra, String nombre) {
        this.idEstadoOrdenCompra = idEstadoOrdenCompra;
        this.nombre = nombre;
    }

    public int getIdEstadoOrdenCompra() {
        return idEstadoOrdenCompra;
    }

    public void setIdEstadoOrdenCompra(int idEstadoOrdenCompra) {
        this.idEstadoOrdenCompra = idEstadoOrdenCompra;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
