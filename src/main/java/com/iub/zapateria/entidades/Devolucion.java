/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Devolucion.
 *
 * @author IUB Software Incorporated
 */
public class Devolucion {

    private int idDevolucion;
    private Factura factura;
    private VarianteZapato varianteZapato;
    private EstadoDevolucion estadoDevolucion;
    private String fecha;
    private String motivo;
    private int cantidadDevuelta;

    public Devolucion() {
    }

    public Devolucion(int idDevolucion, Factura factura, VarianteZapato varianteZapato, EstadoDevolucion estadoDevolucion, String fecha, String motivo, int cantidadDevuelta) {
        this.idDevolucion = idDevolucion;
        this.factura = factura;
        this.varianteZapato = varianteZapato;
        this.estadoDevolucion = estadoDevolucion;
        this.fecha = fecha;
        this.motivo = motivo;
        this.cantidadDevuelta = cantidadDevuelta;
    }

    public int getIdDevolucion() {
        return idDevolucion;
    }

    public void setIdDevolucion(int idDevolucion) {
        this.idDevolucion = idDevolucion;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public VarianteZapato getVarianteZapato() {
        return varianteZapato;
    }

    public void setVarianteZapato(VarianteZapato varianteZapato) {
        this.varianteZapato = varianteZapato;
    }

    public EstadoDevolucion getEstadoDevolucion() {
        return estadoDevolucion;
    }

    public void setEstadoDevolucion(EstadoDevolucion estadoDevolucion) {
        this.estadoDevolucion = estadoDevolucion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public int getCantidadDevuelta() {
        return cantidadDevuelta;
    }

    public void setCantidadDevuelta(int cantidadDevuelta) {
        this.cantidadDevuelta = cantidadDevuelta;
    }

    @Override
    public String toString() {
        return "DEV-" + idDevolucion + " " + varianteZapato;
    }
}
