/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad EstadoPedido.
 *
 * @author IUB Software Incorporated
 */
public class EstadoPedido {

    private int idEstadoPedido;
    private String nombre;

    public EstadoPedido() {
    }

    public EstadoPedido(int idEstadoPedido, String nombre) {
        this.idEstadoPedido = idEstadoPedido;
        this.nombre = nombre;
    }

    public int getIdEstadoPedido() {
        return idEstadoPedido;
    }

    public void setIdEstadoPedido(int idEstadoPedido) {
        this.idEstadoPedido = idEstadoPedido;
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
