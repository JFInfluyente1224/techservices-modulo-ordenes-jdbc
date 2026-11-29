package com.techservices.moduloordenes.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Entidad que representa una Orden de Servicio Tecnológico dentro del sistema TechServices.
 * Cumple con el estándar JavaBeans (atributos privados, constructores, getters y setters).
 * 
 * @author Juan Felipe Castañeda Cortes
 * @version 1.0
 */
public class OrdenServicio {

    private int idOrden;
    private String codigoOrden;
    private String clienteNombre;
    private String servicioSolicitado;
    private String tecnicoAsignado;
    private String estado;
    private BigDecimal valorEstimado;
    private Timestamp fechaRegistro;

    public OrdenServicio() {
    }

    public OrdenServicio(String codigoOrden, String clienteNombre, String servicioSolicitado,
                         String tecnicoAsignado, String estado, BigDecimal valorEstimado) {
        this.codigoOrden = codigoOrden;
        this.clienteNombre = clienteNombre;
        this.servicioSolicitado = servicioSolicitado;
        this.tecnicoAsignado = tecnicoAsignado;
        this.estado = estado;
        this.valorEstimado = valorEstimado;
    }

    public OrdenServicio(int idOrden, String codigoOrden, String clienteNombre, String servicioSolicitado,
                         String tecnicoAsignado, String estado, BigDecimal valorEstimado, Timestamp fechaRegistro) {
        this.idOrden = idOrden;
        this.codigoOrden = codigoOrden;
        this.clienteNombre = clienteNombre;
        this.servicioSolicitado = servicioSolicitado;
        this.tecnicoAsignado = tecnicoAsignado;
        this.estado = estado;
        this.valorEstimado = valorEstimado;
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public String getCodigoOrden() {
        return codigoOrden;
    }

    public void setCodigoOrden(String codigoOrden) {
        this.codigoOrden = codigoOrden;
    }

    public String getClienteNombre() {
        return clienteNombre;
    }

    public void setClienteNombre(String clienteNombre) {
        this.clienteNombre = clienteNombre;
    }

    public String getServicioSolicitado() {
        return servicioSolicitado;
    }

    public void setServicioSolicitado(String servicioSolicitado) {
        this.servicioSolicitado = servicioSolicitado;
    }

    public String getTecnicoAsignado() {
        return tecnicoAsignado;
    }

    public void setTecnicoAsignado(String tecnicoAsignado) {
        this.tecnicoAsignado = tecnicoAsignado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getValorEstimado() {
        return valorEstimado;
    }

    public void setValorEstimado(BigDecimal valorEstimado) {
        this.valorEstimado = valorEstimado;
    }

    public Timestamp getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Timestamp fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Código: %s | Cliente: %s | Servicio: %s | Técnico: %s | Estado: %s | Valor: $%s",
                idOrden, codigoOrden, clienteNombre, servicioSolicitado, tecnicoAsignado, estado, valorEstimado);
    }
}
