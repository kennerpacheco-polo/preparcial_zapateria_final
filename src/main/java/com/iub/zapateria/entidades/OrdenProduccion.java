/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad OrdenProduccion.
 *
 * @author IUB Software Incorporated
 */
public class OrdenProduccion {

    private int idOrdenProduccion;
    private String fechaInicio;
    private String fechaEstimadaEntrega;
    private int cantidadFabricar;
    private EstadoProduccion estadoProduccion;
    private VarianteZapato varianteZapato;
    private Trabajador trabajador;
    private EtapaProduccion etapaProduccion;
    private Bodega bodega;

    public OrdenProduccion() {
    }

    public OrdenProduccion(int idOrdenProduccion, String fechaInicio, String fechaEstimadaEntrega, int cantidadFabricar, EstadoProduccion estadoProduccion, VarianteZapato varianteZapato, Trabajador trabajador, EtapaProduccion etapaProduccion, Bodega bodega) {
        this.idOrdenProduccion = idOrdenProduccion;
        this.fechaInicio = fechaInicio;
        this.fechaEstimadaEntrega = fechaEstimadaEntrega;
        this.cantidadFabricar = cantidadFabricar;
        this.estadoProduccion = estadoProduccion;
        this.varianteZapato = varianteZapato;
        this.trabajador = trabajador;
        this.etapaProduccion = etapaProduccion;
        this.bodega = bodega;
    }

    public int getIdOrdenProduccion() {
        return idOrdenProduccion;
    }

    public void setIdOrdenProduccion(int idOrdenProduccion) {
        this.idOrdenProduccion = idOrdenProduccion;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaEstimadaEntrega() {
        return fechaEstimadaEntrega;
    }

    public void setFechaEstimadaEntrega(String fechaEstimadaEntrega) {
        this.fechaEstimadaEntrega = fechaEstimadaEntrega;
    }

    public int getCantidadFabricar() {
        return cantidadFabricar;
    }

    public void setCantidadFabricar(int cantidadFabricar) {
        this.cantidadFabricar = cantidadFabricar;
    }

    public EstadoProduccion getEstadoProduccion() {
        return estadoProduccion;
    }

    public void setEstadoProduccion(EstadoProduccion estadoProduccion) {
        this.estadoProduccion = estadoProduccion;
    }

    public VarianteZapato getVarianteZapato() {
        return varianteZapato;
    }

    public void setVarianteZapato(VarianteZapato varianteZapato) {
        this.varianteZapato = varianteZapato;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }

    public EtapaProduccion getEtapaProduccion() {
        return etapaProduccion;
    }

    public void setEtapaProduccion(EtapaProduccion etapaProduccion) {
        this.etapaProduccion = etapaProduccion;
    }

    public Bodega getBodega() {
        return bodega;
    }

    public void setBodega(Bodega bodega) {
        this.bodega = bodega;
    }

    @Override
    public String toString() {
        return "OP-" + idOrdenProduccion + " " + varianteZapato;
    }
}
