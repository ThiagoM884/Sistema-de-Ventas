package com.sistemaventas.entities;

import com.sistemaventas.dao.GenericDAOImpl;
import com.sistemaventas.dao.VentaDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.Serializable;
import java.time.LocalDate;

public class VentaTest implements Serializable {

    GenericDAOImpl<Venta> ventaDao;

    @BeforeEach
    void setUp(){
        ventaDao = new VentaDAO();
    }

    @Test
    void crearVenta(){
        ventaDao.create(new Venta(null, LocalDate.now()));
    }
}
