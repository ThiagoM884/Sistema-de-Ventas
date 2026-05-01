package com.sistemaventas.entities;

import com.sistemaventas.dao.GenericDAOImpl;
import com.sistemaventas.dao.ProductoDAO;
import com.sistemaventas.util.HibernateUtil;
import org.hibernate.Session;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.Serializable;

public class ProductTest implements Serializable {
    GenericDAOImpl<Producto> daoProducto;

    @BeforeEach
    void setUp(){
        daoProducto = new ProductoDAO();
    }

    @Test
    void crearTablaProductos(){
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.close();
    }

    @Test
    void crearProducto(){

        daoProducto.create(new Producto(null, "Tafirol Plus 500mg", 4500.00f, 2));
    }

    @Test
    void editarProducto(){
        Producto p_1 = new Producto(1L, "Tafirol Plus 500mg", 5500.00f, 6);
        daoProducto.update(p_1);
    }


}
