/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Turno.
 *
 * @author IUB Software Incorporated
 */
public class Turno {

    private int idTurno;
    private String nombre;

    public Turno() {
    }

    public Turno(int idTurno, String nombre) {
        this.idTurno = idTurno;
        this.nombre = nombre;
    }

    public int getIdTurno() {
        return idTurno;
    }

    public void setIdTurno(int idTurno) {
        this.idTurno = idTurno;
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
