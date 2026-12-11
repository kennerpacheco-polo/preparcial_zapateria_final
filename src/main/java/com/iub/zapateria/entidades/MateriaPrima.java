/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad MateriaPrima.
 *
 * @author IUB Software Incorporated
 */
public class MateriaPrima {

    private int idMateriaPrima;
    private String nombre;
    private UnidadMedida unidadMedida;
    private double stock;

    public MateriaPrima() {
    }

    public MateriaPrima(int idMateriaPrima, String nombre, UnidadMedida unidadMedida, double stock) {
        this.idMateriaPrima = idMateriaPrima;
        this.nombre = nombre;
        this.unidadMedida = unidadMedida;
        this.stock = stock;
    }

    public int getIdMateriaPrima() {
        return idMateriaPrima;
    }

    public void setIdMateriaPrima(int idMateriaPrima) {
        this.idMateriaPrima = idMateriaPrima;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public UnidadMedida getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(UnidadMedida unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public double getStock() {
        return stock;
    }

    public void setStock(double stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return nombre + (unidadMedida == null ? "" : " (" + unidadMedida.getAbreviatura() + ")");
    }
}
