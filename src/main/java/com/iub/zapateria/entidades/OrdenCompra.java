/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad OrdenCompra.
 *
 * @author IUB Software Incorporated
 */
public class OrdenCompra {

    private int idOrdenCompra;
    private Proveedor proveedor;
    private String fechaEmision;
    private EstadoOrdenCompra estadoOrdenCompra;

    public OrdenCompra() {
    }

    public OrdenCompra(int idOrdenCompra, Proveedor proveedor, String fechaEmision, EstadoOrdenCompra estadoOrdenCompra) {
        this.idOrdenCompra = idOrdenCompra;
        this.proveedor = proveedor;
        this.fechaEmision = fechaEmision;
        this.estadoOrdenCompra = estadoOrdenCompra;
    }

    public int getIdOrdenCompra() {
        return idOrdenCompra;
    }

    public void setIdOrdenCompra(int idOrdenCompra) {
        this.idOrdenCompra = idOrdenCompra;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public EstadoOrdenCompra getEstadoOrdenCompra() {
        return estadoOrdenCompra;
    }

    public void setEstadoOrdenCompra(EstadoOrdenCompra estadoOrdenCompra) {
        this.estadoOrdenCompra = estadoOrdenCompra;
    }

    @Override
    public String toString() {
        return "OC-" + idOrdenCompra + " " + proveedor;
    }
}
