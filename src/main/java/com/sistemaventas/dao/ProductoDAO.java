package com.sistemaventas.dao;

import com.sistemaventas.entities.Producto;

public class ProductoDAO extends GenericDAOImpl<Producto>{
    public ProductoDAO() {
        super(Producto.class);
    }

}
