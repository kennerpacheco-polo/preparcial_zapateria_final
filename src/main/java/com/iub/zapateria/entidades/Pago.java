/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Pago.
 *
 * @author IUB Software Incorporated
 */
public class Pago {

    private int idPago;
    private Factura factura;
    private MetodoPago metodoPago;
    private String fecha;
    private double monto;
    private String referencia;

    public Pago() {
    }

    public Pago(int idPago, Factura factura, MetodoPago metodoPago, String fecha, double monto, String referencia) {
        this.idPago = idPago;
        this.factura = factura;
        this.metodoPago = metodoPago;
        this.fecha = fecha;
        this.monto = monto;
        this.referencia = referencia;
    }

    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    @Override
    public String toString() {
        return referencia;
    }
}
