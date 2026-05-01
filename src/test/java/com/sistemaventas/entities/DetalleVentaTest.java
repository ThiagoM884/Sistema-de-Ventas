package com.sistemaventas.entities;

import com.sistemaventas.dao.DetalleVentaDAO;
import com.sistemaventas.dao.GenericDAOImpl;
import com.sistemaventas.dao.ProductoDAO;
import com.sistemaventas.dao.VentaDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

public class DetalleVentaTest {
    DetalleVentaDAO dvDao;
    GenericDAOImpl<Producto> productoDao;
    GenericDAOImpl<Venta> ventaDao;

    @BeforeEach
    void setUp(){
        dvDao = new DetalleVentaDAO();
        productoDao = new ProductoDAO();
        ventaDao = new VentaDAO();
    }

    @Test
    void crearDetalleVenta(){
        DetalleVenta dv_1 = new DetalleVenta(null, 5);
        DetalleVenta dv_2 = new DetalleVenta(null, 5);
        DetalleVenta dv_3 = new DetalleVenta(null, 5);
        DetalleVenta dv_4 = new DetalleVenta(null, 2);
        DetalleVenta dv_5 = new DetalleVenta(null, 8);
        Producto p_1 = new Producto(null, "Paracetamol 1g ", 3500.00f, 6);
        Producto p_2 = new Producto(null, "Refenax gotas", 5700.00f, 3);
        Venta v_1 = new Venta(null, LocalDate.of(2026,4,29));
        productoDao.create(p_1);
        productoDao.create(p_2);
        ventaDao.create(v_1);

        dv_1.setProducto(p_1);
        dv_2.setProducto(p_1);
        dv_3.setProducto(p_1);
        dv_4.setProducto(p_2);
        dv_5.setProducto(p_2);

        dv_1.setVenta(v_1);
        dv_2.setVenta(v_1);
        dv_3.setVenta(v_1);
        dv_4.setVenta(v_1);
        dv_5.setVenta(v_1);

        dvDao.create(dv_1);
        dvDao.create(dv_2);
        dvDao.create(dv_3);
        dvDao.create(dv_4);
        dvDao.create(dv_5);

        System.out.println(dvDao.productosPorIngresosEntreFechas(LocalDate.of(2026,4,28), LocalDate.now()));
        System.out.println(dvDao.masVendidosEntreFechas(LocalDate.of(2026,4,28), LocalDate.now()));
        System.out.println(dvDao.ventasPorDiaEntreFechas(LocalDate.of(2026,4,26),LocalDate.now()));
        System.out.println(dvDao.ventasdelDia());
        System.out.println(dvDao.ventasGeneradasEnPerido(LocalDate.of(2026,4,25), LocalDate.now()));


    }
}
