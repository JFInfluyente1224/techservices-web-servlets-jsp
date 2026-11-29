package com.techservices.web.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Modelo JavaBean que representa una Orden de Servicio en la capa Web.
 * 
 * @author Juan Felipe Castañeda Cortes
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

    public int getIdOrden() { return idOrden; }
    public void setIdOrden(int idOrden) { this.idOrden = idOrden; }

    public String getCodigoOrden() { return codigoOrden; }
    public void setCodigoOrden(String codigoOrden) { this.codigoOrden = codigoOrden; }

    public String getClienteNombre() { return clienteNombre; }
    public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }

    public String getServicioSolicitado() { return servicioSolicitado; }
    public void setServicioSolicitado(String servicioSolicitado) { this.servicioSolicitado = servicioSolicitado; }

    public String getTecnicoAsignado() { return tecnicoAsignado; }
    public void setTecnicoAsignado(String tecnicoAsignado) { this.tecnicoAsignado = tecnicoAsignado; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public BigDecimal getValorEstimado() { return valorEstimado; }
    public void setValorEstimado(BigDecimal valorEstimado) { this.valorEstimado = valorEstimado; }

    public Timestamp getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Timestamp fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}
