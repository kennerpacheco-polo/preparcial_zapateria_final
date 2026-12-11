/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad RecepcionCompra.
 *
 * @author IUB Software Incorporated
 */
public class RecepcionCompra {

    private int idRecepcion;
    private OrdenCompra ordenCompra;
    private Bodega bodega;
    private String fechaRecepcion;

    public RecepcionCompra() {
    }

    public RecepcionCompra(int idRecepcion, OrdenCompra ordenCompra, Bodega bodega, String fechaRecepcion) {
        this.idRecepcion = idRecepcion;
        this.ordenCompra = ordenCompra;
        this.bodega = bodega;
        this.fechaRecepcion = fechaRecepcion;
    }

    public int getIdRecepcion() {
        return idRecepcion;
    }

    public void setIdRecepcion(int idRecepcion) {
        this.idRecepcion = idRecepcion;
    }

    public OrdenCompra getOrdenCompra() {
        return ordenCompra;
    }

    public void setOrdenCompra(OrdenCompra ordenCompra) {
        this.ordenCompra = ordenCompra;
    }

    public Bodega getBodega() {
        return bodega;
    }

    public void setBodega(Bodega bodega) {
        this.bodega = bodega;
    }

    public String getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(String fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    @Override
    public String toString() {
        return "REC-" + idRecepcion + " (" + ordenCompra + ")";
    }
}
