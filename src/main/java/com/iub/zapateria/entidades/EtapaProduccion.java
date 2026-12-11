/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad EtapaProduccion.
 *
 * @author IUB Software Incorporated
 */
public class EtapaProduccion {

    private int idEtapa;
    private String nombre;

    public EtapaProduccion() {
    }

    public EtapaProduccion(int idEtapa, String nombre) {
        this.idEtapa = idEtapa;
        this.nombre = nombre;
    }

    public int getIdEtapa() {
        return idEtapa;
    }

    public void setIdEtapa(int idEtapa) {
        this.idEtapa = idEtapa;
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
