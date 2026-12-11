/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Envio.
 *
 * @author IUB Software Incorporated
 */
public class Envio {

    private int idEnvio;
    private String numeroGuia;
    private Pedido pedido;
    private Vehiculo vehiculo;
    private Trabajador trabajador;
    private EstadoEnvio estadoEnvio;
    private String fechaEnvio;
    private String fechaEntrega;

    public Envio() {
    }

    public Envio(int idEnvio, String numeroGuia, Pedido pedido, Vehiculo vehiculo, Trabajador trabajador, EstadoEnvio estadoEnvio, String fechaEnvio, String fechaEntrega) {
        this.idEnvio = idEnvio;
        this.numeroGuia = numeroGuia;
        this.pedido = pedido;
        this.vehiculo = vehiculo;
        this.trabajador = trabajador;
        this.estadoEnvio = estadoEnvio;
        this.fechaEnvio = fechaEnvio;
        this.fechaEntrega = fechaEntrega;
    }

    public int getIdEnvio() {
        return idEnvio;
    }

    public void setIdEnvio(int idEnvio) {
        this.idEnvio = idEnvio;
    }

    public String getNumeroGuia() {
        return numeroGuia;
    }

    public void setNumeroGuia(String numeroGuia) {
        this.numeroGuia = numeroGuia;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }

    public EstadoEnvio getEstadoEnvio() {
        return estadoEnvio;
    }

    public void setEstadoEnvio(EstadoEnvio estadoEnvio) {
        this.estadoEnvio = estadoEnvio;
    }

    public String getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(String fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public String getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    @Override
    public String toString() {
        return numeroGuia;
    }
}
