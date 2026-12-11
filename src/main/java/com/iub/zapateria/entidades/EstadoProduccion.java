/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad EstadoProduccion.
 *
 * @author IUB Software Incorporated
 */
public class EstadoProduccion {

    private int idEstadoProduccion;
    private String nombre;

    public EstadoProduccion() {
    }

    public EstadoProduccion(int idEstadoProduccion, String nombre) {
        this.idEstadoProduccion = idEstadoProduccion;
        this.nombre = nombre;
    }

    public int getIdEstadoProduccion() {
        return idEstadoProduccion;
    }

    public void setIdEstadoProduccion(int idEstadoProduccion) {
        this.idEstadoProduccion = idEstadoProduccion;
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
