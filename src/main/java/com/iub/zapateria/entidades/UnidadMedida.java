/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad UnidadMedida.
 *
 * @author IUB Software Incorporated
 */
public class UnidadMedida {

    private int idUnidadMedida;
    private String abreviatura;
    private String nombre;

    public UnidadMedida() {
    }

    public UnidadMedida(int idUnidadMedida, String abreviatura, String nombre) {
        this.idUnidadMedida = idUnidadMedida;
        this.abreviatura = abreviatura;
        this.nombre = nombre;
    }

    public int getIdUnidadMedida() {
        return idUnidadMedida;
    }

    public void setIdUnidadMedida(int idUnidadMedida) {
        this.idUnidadMedida = idUnidadMedida;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre + " (" + abreviatura + ")";
    }
}
