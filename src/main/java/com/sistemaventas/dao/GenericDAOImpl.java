package com.sistemaventas.dao;

import com.sistemaventas.util.HibernateUtil;
import jakarta.persistence.PersistenceException;
import org.hibernate.Session;

import java.time.Period;
import java.util.List;

public abstract class GenericDAOImpl <T> implements GenericDAO<T> {

    Class<T> entityClass;

    public GenericDAOImpl (Class<T> entityClass){
        this.entityClass = entityClass;
    }

    public Session getSession(){
        return HibernateUtil.getSessionFactory().openSession();
    }

    @Override
    public List<T> findAll() {
        Session session = getSession();

        List<T> objects = session.createQuery("FROM " + this.entityClass, entityClass).list();

        session.close();

        return objects;
    }

    @Override
    public T findById(Long id) {
        Session session = getSession();

        T object = session.find(entityClass, id);
        session.close();
        return object;
    }

    @Override
    public T create(T object) {
        Session session = getSession();
        try{
            session.beginTransaction();
            session.persist(object);
            session.getTransaction().commit();
        }catch (PersistenceException e){
            e.printStackTrace();
            session.getTransaction().rollback();
        }finally {
            session.close();
        }

        return object;
    }

    @Override
    public T update(T object) {
        Session session = getSession();
        try{
            session.beginTransaction();
            session.merge(object);
            session.getTransaction().commit();
        }catch (PersistenceException e){
            e.printStackTrace();
            session.getTransaction().rollback();
        }finally {
            session.close();
        }

        return object;
    }

    @Override
    public boolean delete(Long id) {
        Session session = getSession();
        T object = this.findById(id);
        try{
            session.beginTransaction();
            session.persist(object);
            session.getTransaction().commit();
        }catch (PersistenceException e){
            e.printStackTrace();
            session.getTransaction().rollback();
            return false;
        }finally {
            session.close();
        }

        return true;
    }
}
