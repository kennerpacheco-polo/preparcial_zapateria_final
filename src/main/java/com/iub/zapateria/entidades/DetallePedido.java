/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad DetallePedido.
 *
 * @author IUB Software Incorporated
 */
public class DetallePedido {

    private int idDetallePedido;
    private Pedido pedido;
    private VarianteZapato varianteZapato;
    private int cantidad;
    private double precioUnitario;

    public DetallePedido() {
    }

    public DetallePedido(int idDetallePedido, Pedido pedido, VarianteZapato varianteZapato, int cantidad, double precioUnitario) {
        this.idDetallePedido = idDetallePedido;
        this.pedido = pedido;
        this.varianteZapato = varianteZapato;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public int getIdDetallePedido() {
        return idDetallePedido;
    }

    public void setIdDetallePedido(int idDetallePedido) {
        this.idDetallePedido = idDetallePedido;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public VarianteZapato getVarianteZapato() {
        return varianteZapato;
    }

    public void setVarianteZapato(VarianteZapato varianteZapato) {
        this.varianteZapato = varianteZapato;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    @Override
    public String toString() {
        return varianteZapato + " x " + cantidad;
    }
}
