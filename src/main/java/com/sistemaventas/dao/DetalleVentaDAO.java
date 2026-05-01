package com.sistemaventas.dao;

import com.sistemaventas.dto.ProductoCantidadDTO;
import com.sistemaventas.dto.ProductoIngresoDTO;
import com.sistemaventas.dto.VentasPorDiaDTO;
import com.sistemaventas.entities.DetalleVenta;
import jakarta.persistence.Query;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

public class DetalleVentaDAO extends GenericDAOImpl<DetalleVenta> {

    public DetalleVentaDAO() {
        super(DetalleVenta.class);
    }


    public List<ProductoIngresoDTO> productosPorIngresosEntreFechas(LocalDate fechaMin, LocalDate fechaMax){
        Session session = getSession();


        Query query = session.createQuery(
                "SELECT new ProductoIngresoDTO(p.nombre, SUM(dv.cantidad), SUM(dv.precioUnitario * dv.cantidad)) " +
                "FROM DetalleVenta dv " +
                "JOIN dv.producto p " + " JOIN dv.venta v WHERE v.fecha BETWEEN :fechaMin AND :fechaMax " +
                        "GROUP BY p.nombre  ORDER BY SUM(dv.precioUnitario*dv.cantidad) DESC"
                , ProductoIngresoDTO.class);
        query.setMaxResults(5);
        query.setParameter("fechaMin", fechaMin);
        query.setParameter("fechaMax", fechaMax);


        List<ProductoIngresoDTO> reporte = query.getResultList();
        session.close();
        return reporte;
    }

    public List<ProductoCantidadDTO> masVendidosEntreFechas(LocalDate fechaMin, LocalDate fechaMax){
        Session session = getSession();


        Query query = session.createQuery(
                "SELECT new ProductoCantidadDTO(p.nombre, SUM(dv.cantidad))" +
                        "FROM DetalleVenta dv " +
                        "JOIN dv.producto p " + " JOIN dv.venta v WHERE v.fecha BETWEEN :fechaMin AND :fechaMax " +
                        "GROUP BY p.nombre  ORDER BY SUM(dv.cantidad) DESC"
                , ProductoCantidadDTO.class);
        query.setMaxResults(5);
        query.setParameter("fechaMin", fechaMin);
        query.setParameter("fechaMax", fechaMax);


        List<ProductoCantidadDTO> reporte = query.getResultList();
        session.close();
        return reporte;
    }

    public List<VentasPorDiaDTO> ventasdelDia(){
        Session session = getSession();

        Query query = session.createQuery("SELECT new VentasPorDiaDTO(v.fecha, SUM(dv.precioUnitario * dv.cantidad)) " +
                                "FROM DetalleVenta dv JOIN Venta v ON (v.id = dv.venta.id)" +
                                "WHERE v.fecha = :fechaHoy" +
                                " GROUP BY v.fecha", VentasPorDiaDTO.class);
        query.setParameter("fechaHoy", LocalDate.now());
        List<VentasPorDiaDTO> venta = query.getResultList();
        session.close();
        return venta;
    }
    public List<VentasPorDiaDTO> ventasPorDiaEntreFechas(LocalDate fechaMin, LocalDate fechaMax){
        Session session = getSession();

        Query query = session.createQuery("SELECT new VentasPorDiaDTO(v.fecha, SUM(dv.precioUnitario * dv.cantidad)) " +
                                "FROM DetalleVenta dv JOIN dv.venta v " +
                                "WHERE v.fecha BETWEEN :fechaMin AND :fechaMax " +
                                 "GROUP BY  v.fecha ORDER BY SUM(dv.precioUnitario * dv.cantidad) DESC", VentasPorDiaDTO.class);

        query.setParameter("fechaMin", fechaMin);
        query.setParameter("fechaMax", fechaMax);

        List<VentasPorDiaDTO> ventas = query.getResultList();
        session.close();
        return ventas;
    }

    public Double ventasGeneradasEnPerido(LocalDate fechaMin, LocalDate fechaMax){

        Session session = getSession();
        Query query = session.createQuery("SELECT SUM(dv.cantidad * dv.precioUnitario) FROM DetalleVenta dv JOIN dv.venta v " +
                "WHERE v.fecha BETWEEN :fechaMin AND :fechaMax", Object.class);
        query.setParameter("fechaMin", fechaMin);
        query.setParameter("fechaMax", fechaMax);

        Double totalGenerado = (Double) query.getSingleResultOrNull();

        session.close();
        return totalGenerado;
    }


}
