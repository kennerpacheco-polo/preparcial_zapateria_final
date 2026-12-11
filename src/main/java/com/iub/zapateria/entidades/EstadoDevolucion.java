/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad EstadoDevolucion.
 *
 * @author IUB Software Incorporated
 */
public class EstadoDevolucion {

    private int idEstadoDevolucion;
    private String nombre;

    public EstadoDevolucion() {
    }

    public EstadoDevolucion(int idEstadoDevolucion, String nombre) {
        this.idEstadoDevolucion = idEstadoDevolucion;
        this.nombre = nombre;
    }

    public int getIdEstadoDevolucion() {
        return idEstadoDevolucion;
    }

    public void setIdEstadoDevolucion(int idEstadoDevolucion) {
        this.idEstadoDevolucion = idEstadoDevolucion;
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
