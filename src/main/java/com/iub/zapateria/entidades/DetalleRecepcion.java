/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad DetalleRecepcion.
 *
 * @author IUB Software Incorporated
 */
public class DetalleRecepcion {

    private int idDetalleRecepcion;
    private RecepcionCompra recepcionCompra;
    private MateriaPrima materiaPrima;
    private double cantidadRecibida;

    public DetalleRecepcion() {
    }

    public DetalleRecepcion(int idDetalleRecepcion, RecepcionCompra recepcionCompra, MateriaPrima materiaPrima, double cantidadRecibida) {
        this.idDetalleRecepcion = idDetalleRecepcion;
        this.recepcionCompra = recepcionCompra;
        this.materiaPrima = materiaPrima;
        this.cantidadRecibida = cantidadRecibida;
    }

    public int getIdDetalleRecepcion() {
        return idDetalleRecepcion;
    }

    public void setIdDetalleRecepcion(int idDetalleRecepcion) {
        this.idDetalleRecepcion = idDetalleRecepcion;
    }

    public RecepcionCompra getRecepcionCompra() {
        return recepcionCompra;
    }

    public void setRecepcionCompra(RecepcionCompra recepcionCompra) {
        this.recepcionCompra = recepcionCompra;
    }

    public MateriaPrima getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(MateriaPrima materiaPrima) {
        this.materiaPrima = materiaPrima;
    }

    public double getCantidadRecibida() {
        return cantidadRecibida;
    }

    public void setCantidadRecibida(double cantidadRecibida) {
        this.cantidadRecibida = cantidadRecibida;
    }

    @Override
    public String toString() {
        return materiaPrima + " x " + cantidadRecibida;
    }
}
