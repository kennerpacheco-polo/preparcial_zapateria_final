/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Vehiculo.
 *
 * @author IUB Software Incorporated
 */
public class Vehiculo {

    private int idVehiculo;
    private String placa;
    private TipoVehiculo tipoVehiculo;

    public Vehiculo() {
    }

    public Vehiculo(int idVehiculo, String placa, TipoVehiculo tipoVehiculo) {
        this.idVehiculo = idVehiculo;
        this.placa = placa;
        this.tipoVehiculo = tipoVehiculo;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public TipoVehiculo getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(TipoVehiculo tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    @Override
    public String toString() {
        return placa + " (" + tipoVehiculo + ")";
    }
}
