/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Pedido.
 *
 * @author IUB Software Incorporated
 */
public class Pedido {

    private int idPedido;
    private Cliente cliente;
    private DireccionEnvio direccionEnvio;
    private Trabajador trabajador;
    private EstadoPedido estadoPedido;
    private String fecha;
    private double valorEstimado;

    public Pedido() {
    }

    public Pedido(int idPedido, Cliente cliente, DireccionEnvio direccionEnvio, Trabajador trabajador, EstadoPedido estadoPedido, String fecha, double valorEstimado) {
        this.idPedido = idPedido;
        this.cliente = cliente;
        this.direccionEnvio = direccionEnvio;
        this.trabajador = trabajador;
        this.estadoPedido = estadoPedido;
        this.fecha = fecha;
        this.valorEstimado = valorEstimado;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public DireccionEnvio getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(DireccionEnvio direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }

    public EstadoPedido getEstadoPedido() {
        return estadoPedido;
    }

    public void setEstadoPedido(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getValorEstimado() {
        return valorEstimado;
    }

    public void setValorEstimado(double valorEstimado) {
        this.valorEstimado = valorEstimado;
    }

    @Override
    public String toString() {
        return "PED-" + idPedido + " " + cliente;
    }
}
