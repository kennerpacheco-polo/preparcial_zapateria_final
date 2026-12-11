/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad AreaEmpresa.
 *
 * @author IUB Software Incorporated
 */
public class AreaEmpresa {

    private int idArea;
    private String nombre;

    public AreaEmpresa() {
    }

    public AreaEmpresa(int idArea, String nombre) {
        this.idArea = idArea;
        this.nombre = nombre;
    }

    public int getIdArea() {
        return idArea;
    }

    public void setIdArea(int idArea) {
        this.idArea = idArea;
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
