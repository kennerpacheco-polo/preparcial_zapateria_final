/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Contrato.
 *
 * @author IUB Software Incorporated
 */
public class Contrato {

    private int idContrato;
    private Trabajador trabajador;
    private TipoContrato tipoContrato;
    private String fechaInicio;
    private String fechaFin;
    private double salarioPactado;

    public Contrato() {
    }

    public Contrato(int idContrato, Trabajador trabajador, TipoContrato tipoContrato, String fechaInicio, String fechaFin, double salarioPactado) {
        this.idContrato = idContrato;
        this.trabajador = trabajador;
        this.tipoContrato = tipoContrato;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.salarioPactado = salarioPactado;
    }

    public int getIdContrato() {
        return idContrato;
    }

    public void setIdContrato(int idContrato) {
        this.idContrato = idContrato;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }

    public TipoContrato getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(TipoContrato tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getSalarioPactado() {
        return salarioPactado;
    }

    public void setSalarioPactado(double salarioPactado) {
        this.salarioPactado = salarioPactado;
    }

    @Override
    public String toString() {
        return "Contrato " + idContrato + " - " + trabajador;
    }
}
