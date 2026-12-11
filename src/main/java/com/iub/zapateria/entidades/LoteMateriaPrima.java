/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad LoteMateriaPrima.
 *
 * @author IUB Software Incorporated
 */
public class LoteMateriaPrima {

    private int idLote;
    private String codigoLote;
    private MateriaPrima materiaPrima;
    private Bodega bodega;
    private String fechaIngreso;
    private double cantidad;

    public LoteMateriaPrima() {
    }

    public LoteMateriaPrima(int idLote, String codigoLote, MateriaPrima materiaPrima, Bodega bodega, String fechaIngreso, double cantidad) {
        this.idLote = idLote;
        this.codigoLote = codigoLote;
        this.materiaPrima = materiaPrima;
        this.bodega = bodega;
        this.fechaIngreso = fechaIngreso;
        this.cantidad = cantidad;
    }

    public int getIdLote() {
        return idLote;
    }

    public void setIdLote(int idLote) {
        this.idLote = idLote;
    }

    public String getCodigoLote() {
        return codigoLote;
    }

    public void setCodigoLote(String codigoLote) {
        this.codigoLote = codigoLote;
    }

    public MateriaPrima getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(MateriaPrima materiaPrima) {
        this.materiaPrima = materiaPrima;
    }

    public Bodega getBodega() {
        return bodega;
    }

    public void setBodega(Bodega bodega) {
        this.bodega = bodega;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return codigoLote;
    }
}
