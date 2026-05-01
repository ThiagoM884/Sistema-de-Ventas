package com.sistemaventas.dto;

public class ProductoCantidadDTO {
    private String nombre;
    private Long cantidadVendida;

    public ProductoCantidadDTO(){}

    public ProductoCantidadDTO(String nombre, Long cantidadVendida) {
        this.nombre = nombre;
        this.cantidadVendida = cantidadVendida;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getCantidadVendida() {
        return cantidadVendida;
    }

    public void setCantidadVendida(Long cantidadVendida) {
        this.cantidadVendida = cantidadVendida;
    }

    @Override
    public String toString() {
        return "ProductoCantidadDTO{" +
                "nombre='" + nombre + '\'' +
                ", cantidadVendida=" + cantidadVendida +
                '}';
    }
}
