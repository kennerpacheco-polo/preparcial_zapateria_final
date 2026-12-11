/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad ModeloZapato.
 *
 * @author IUB Software Incorporated
 */
public class ModeloZapato {

    private int idModelo;
    private String referencia;
    private String nombre;

    public ModeloZapato() {
    }

    public ModeloZapato(int idModelo, String referencia, String nombre) {
        this.idModelo = idModelo;
        this.referencia = referencia;
        this.nombre = nombre;
    }

    public int getIdModelo() {
        return idModelo;
    }

    public void setIdModelo(int idModelo) {
        this.idModelo = idModelo;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return referencia + " - " + nombre;
    }
}
