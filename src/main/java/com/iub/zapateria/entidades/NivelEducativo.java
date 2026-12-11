/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad NivelEducativo.
 *
 * @author IUB Software Incorporated
 */
public class NivelEducativo {

    private int idNivelEducativo;
    private String nombre;

    public NivelEducativo() {
    }

    public NivelEducativo(int idNivelEducativo, String nombre) {
        this.idNivelEducativo = idNivelEducativo;
        this.nombre = nombre;
    }

    public int getIdNivelEducativo() {
        return idNivelEducativo;
    }

    public void setIdNivelEducativo(int idNivelEducativo) {
        this.idNivelEducativo = idNivelEducativo;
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
