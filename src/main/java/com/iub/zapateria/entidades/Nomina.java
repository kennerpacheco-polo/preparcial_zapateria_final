/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Nomina.
 *
 * @author IUB Software Incorporated
 */
public class Nomina {

    private int idNomina;
    private Trabajador trabajador;
    private String periodo;
    private double devengado;
    private double deducciones;
    private double netoPagar;

    public Nomina() {
    }

    public Nomina(int idNomina, Trabajador trabajador, String periodo, double devengado, double deducciones, double netoPagar) {
        this.idNomina = idNomina;
        this.trabajador = trabajador;
        this.periodo = periodo;
        this.devengado = devengado;
        this.deducciones = deducciones;
        this.netoPagar = netoPagar;
    }

    public int getIdNomina() {
        return idNomina;
    }

    public void setIdNomina(int idNomina) {
        this.idNomina = idNomina;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public double getDevengado() {
        return devengado;
    }

    public void setDevengado(double devengado) {
        this.devengado = devengado;
    }

    public double getDeducciones() {
        return deducciones;
    }

    public void setDeducciones(double deducciones) {
        this.deducciones = deducciones;
    }

    public double getNetoPagar() {
        return netoPagar;
    }

    public void setNetoPagar(double netoPagar) {
        this.netoPagar = netoPagar;
    }

    @Override
    public String toString() {
        return periodo + " - " + trabajador;
    }
}
