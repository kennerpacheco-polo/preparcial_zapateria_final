/*
 * Proyecto: Sistema de gestión de la zapatería - IUB Software Incorporated
 */

package com.iub.zapateria.entidades;

/**
 * Entidad Trabajador.
 *
 * @author IUB Software Incorporated
 */
public class Trabajador {

    private int idTrabajador;
    private String identificacion;
    private String contacto;
    private Sexo sexo;
    private NivelEducativo nivelEducativo;
    private Cargo cargo;
    private Turno turno;

    public Trabajador() {
    }

    public Trabajador(int idTrabajador, String identificacion, String contacto, Sexo sexo, NivelEducativo nivelEducativo, Cargo cargo, Turno turno) {
        this.idTrabajador = idTrabajador;
        this.identificacion = identificacion;
        this.contacto = contacto;
        this.sexo = sexo;
        this.nivelEducativo = nivelEducativo;
        this.cargo = cargo;
        this.turno = turno;
    }

    public int getIdTrabajador() {
        return idTrabajador;
    }

    public void setIdTrabajador(int idTrabajador) {
        this.idTrabajador = idTrabajador;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public NivelEducativo getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(NivelEducativo nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public Turno getTurno() {
        return turno;
    }

    public void setTurno(Turno turno) {
        this.turno = turno;
    }

    @Override
    public String toString() {
        return identificacion + " (" + cargo + ")";
    }
}
