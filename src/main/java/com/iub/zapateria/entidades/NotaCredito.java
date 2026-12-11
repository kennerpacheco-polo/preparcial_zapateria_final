/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad NotaCredito.
 *
 * @author IUB Software Incorporated
 */
public class NotaCredito {

    private int idNotaCredito;
    private Devolucion devolucion;
    private Factura factura;
    private String fechaEmision;
    private double montoSaldoFavor;

    public NotaCredito() {
    }

    public NotaCredito(int idNotaCredito, Devolucion devolucion, Factura factura, String fechaEmision, double montoSaldoFavor) {
        this.idNotaCredito = idNotaCredito;
        this.devolucion = devolucion;
        this.factura = factura;
        this.fechaEmision = fechaEmision;
        this.montoSaldoFavor = montoSaldoFavor;
    }

    public int getIdNotaCredito() {
        return idNotaCredito;
    }

    public void setIdNotaCredito(int idNotaCredito) {
        this.idNotaCredito = idNotaCredito;
    }

    public Devolucion getDevolucion() {
        return devolucion;
    }

    public void setDevolucion(Devolucion devolucion) {
        this.devolucion = devolucion;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public double getMontoSaldoFavor() {
        return montoSaldoFavor;
    }

    public void setMontoSaldoFavor(double montoSaldoFavor) {
        this.montoSaldoFavor = montoSaldoFavor;
    }

    @Override
    public String toString() {
        return "NC-" + idNotaCredito;
    }
}
