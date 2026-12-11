/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Sexo.
 *
 * @author IUB Software Incorporated
 */
public class Sexo {

    private int idSexo;
    private String nombre;

    public Sexo() {
    }

    public Sexo(int idSexo, String nombre) {
        this.idSexo = idSexo;
        this.nombre = nombre;
    }

    public int getIdSexo() {
        return idSexo;
    }

    public void setIdSexo(int idSexo) {
        this.idSexo = idSexo;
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
