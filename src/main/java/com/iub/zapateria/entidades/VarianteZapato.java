/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad VarianteZapato.
 *
 * @author IUB Software Incorporated
 */
public class VarianteZapato {

    private int idVariante;
    private ModeloZapato modeloZapato;
    private Bodega bodega;
    private int talla;
    private String color;
    private double precioUnitario;
    private int stock;

    public VarianteZapato() {
    }

    public VarianteZapato(int idVariante, ModeloZapato modeloZapato, Bodega bodega, int talla, String color, double precioUnitario, int stock) {
        this.idVariante = idVariante;
        this.modeloZapato = modeloZapato;
        this.bodega = bodega;
        this.talla = talla;
        this.color = color;
        this.precioUnitario = precioUnitario;
        this.stock = stock;
    }

    public int getIdVariante() {
        return idVariante;
    }

    public void setIdVariante(int idVariante) {
        this.idVariante = idVariante;
    }

    public ModeloZapato getModeloZapato() {
        return modeloZapato;
    }

    public void setModeloZapato(ModeloZapato modeloZapato) {
        this.modeloZapato = modeloZapato;
    }

    public Bodega getBodega() {
        return bodega;
    }

    public void setBodega(Bodega bodega) {
        this.bodega = bodega;
    }

    public int getTalla() {
        return talla;
    }

    public void setTalla(int talla) {
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return (modeloZapato == null ? "" : modeloZapato.getNombre()) + " T" + talla + " " + color;
    }
}
