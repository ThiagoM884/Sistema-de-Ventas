package com.sistemaventas.dao;

import java.util.List;

public interface GenericDAO <T>{
    List<T> findAll();
    T findById(Long id);
    T create(T object);
    T update(T object);
    boolean delete(Long id);
}
