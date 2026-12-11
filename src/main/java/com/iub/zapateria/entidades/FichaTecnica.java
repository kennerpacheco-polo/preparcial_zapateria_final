/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad FichaTecnica.
 *
 * @author IUB Software Incorporated
 */
public class FichaTecnica {

    private int idFicha;
    private VarianteZapato varianteZapato;
    private MateriaPrima materiaPrima;
    private double cantidadRequerida;

    public FichaTecnica() {
    }

    public FichaTecnica(int idFicha, VarianteZapato varianteZapato, MateriaPrima materiaPrima, double cantidadRequerida) {
        this.idFicha = idFicha;
        this.varianteZapato = varianteZapato;
        this.materiaPrima = materiaPrima;
        this.cantidadRequerida = cantidadRequerida;
    }

    public int getIdFicha() {
        return idFicha;
    }

    public void setIdFicha(int idFicha) {
        this.idFicha = idFicha;
    }

    public VarianteZapato getVarianteZapato() {
        return varianteZapato;
    }

    public void setVarianteZapato(VarianteZapato varianteZapato) {
        this.varianteZapato = varianteZapato;
    }

    public MateriaPrima getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(MateriaPrima materiaPrima) {
        this.materiaPrima = materiaPrima;
    }

    public double getCantidadRequerida() {
        return cantidadRequerida;
    }

    public void setCantidadRequerida(double cantidadRequerida) {
        this.cantidadRequerida = cantidadRequerida;
    }

    @Override
    public String toString() {
        return "Ficha " + idFicha + " - " + varianteZapato;
    }
}
