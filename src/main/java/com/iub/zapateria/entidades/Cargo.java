/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Cargo.
 *
 * @author IUB Software Incorporated
 */
public class Cargo {

    private int idCargo;
    private String nombre;
    private AreaEmpresa areaEmpresa;

    public Cargo() {
    }

    public Cargo(int idCargo, String nombre, AreaEmpresa areaEmpresa) {
        this.idCargo = idCargo;
        this.nombre = nombre;
        this.areaEmpresa = areaEmpresa;
    }

    public int getIdCargo() {
        return idCargo;
    }

    public void setIdCargo(int idCargo) {
        this.idCargo = idCargo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public AreaEmpresa getAreaEmpresa() {
        return areaEmpresa;
    }

    public void setAreaEmpresa(AreaEmpresa areaEmpresa) {
        this.areaEmpresa = areaEmpresa;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
