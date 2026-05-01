package com.sistemaventas.entities;

import jakarta.persistence.*;

import java.io.Serializable;


@Entity
@Table(name="DETALLE_VENTA")
public class DetalleVenta implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="cantidad", nullable = false)
    private Integer cantidad;

    @Column(name="precio_unitario")
    private Float precioUnitario;

    @ManyToOne
    @JoinColumn(name="id_producto")
    Producto producto;

    @ManyToOne
    @JoinColumn(name="id_venta")
    Venta venta;

    public DetalleVenta(){}

    public DetalleVenta(Long id, Integer cantidad) {
        this.id = id;
        this.cantidad = cantidad;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Float getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(Float precioUnitario) {
        this.precioUnitario = precioUnitario;
    }


    public Venta getVenta() {
        return venta;
    }

    public void setVenta(Venta venta) {
        this.venta = venta;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.precioUnitario = producto.getPrecio();
        this.producto = producto;
    }

    @Override
    public String toString() {
        return "DetalleVenta{" +
                "precioUnitario=" + precioUnitario +
                ", cantidad=" + cantidad +
                ", id=" + id +
                '}';
    }
}
