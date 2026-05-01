package com.sistemaventas.dto;

import java.time.LocalDate;

public class VentasPorDiaDTO {
    private LocalDate fecha;
    private Double totalGenerado;

    public VentasPorDiaDTO(){}

    public VentasPorDiaDTO(LocalDate fecha, Double totalGenerado) {
        this.fecha = fecha;
        this.totalGenerado = totalGenerado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Double getTotalGenerado() {
        return totalGenerado;
    }

    public void setTotalGenerado(Double totalGenerado) {
        this.totalGenerado = totalGenerado;
    }

    @Override
    public String toString() {
        return "VentasPorDiaDTO{" +
                "fecha=" + fecha +
                ", totalGenerado=" + totalGenerado +
                '}';
    }
}
