package com.sistemaventas.dto;

public class ProductoIngresoDTO {


    private String nombreProducto;
    private Long totalVendido;
    private Double montoTotal;

    public ProductoIngresoDTO(){}

    public ProductoIngresoDTO(String nombreProducto, Long totalVendido, Double montoTotal) {
        this.nombreProducto = nombreProducto;
        this.totalVendido = totalVendido;
        this.montoTotal = montoTotal;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public Long getTotalVendido() {
        return totalVendido;
    }

    public void setTotalVendido(Long totalVendido) {
        this.totalVendido = totalVendido;
    }

    public Double getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(Double montoTotal) {
        this.montoTotal = montoTotal;
    }

    @Override
    public String toString() {
        return "ProductoIngresoDTO{" +
                "nombreProducto='" + nombreProducto + '\'' +
                ", totalVendido=" + totalVendido +
                ", montoTotal=" + montoTotal +
                '}';
    }
}
