package com.dao.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.dao.database.ConexionBD;
import com.dao.model.Venta;
import com.dao.model.Videojuego;


public class VentaDaoImpl implements IDao<Venta, Integer>{
    //declarar conexion para consultas
    private Connection connection;
    //sentencia preparada
    private PreparedStatement preQuery;
    
    //modelo
    private Venta venta;
    

    private final String createQuery = "INSERT INTO venta (idVenta, fecha, precioTotal, idCli, idVideoJuego) VALUES (?, ?, ? ,?, ?)";
    private final String selectQuery = "SELECT * FROM venta WHERE idVenta= ?;";
    private final String updateQuery = "UPDATE venta SET fecha = ? , precioTotal = ?, idCli = ? , idVideoJuego = ? WHERE (idVenta = ?);";
    private final String deleteQuery = "DELETE FROM venta WHERE (idVenta= ?);";
    private final String selectAllQuery = "SELECT * FROM venta;";


    public VentaDaoImpl() {
        connection = ConexionBD.getInstance().gConnection();
        venta = new Venta();
        
    }




    @Override
    public boolean createRecord(Venta model) {
        
         try {
            boolean isSuccesfully = false;
            preQuery = connection.prepareStatement(createQuery);
            preQuery.setInt(1, model.getIdVenta());
            preQuery.setDate(2, java.sql.Date.valueOf(model.getFecha));
            preQuery.setDouble(3, model.getPrecioTotal());
            preQuery.setInt(4, model.getIdCli());
            preQuery.setInt(5, model.getIdVideojuego());
            
            isSuccesfully = preQuery.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Ha habido un error grave en la inserción: " + ex.getMessage());
        }
        return isSuccesfully;
    }
        
    

    @Override
    public Venta readRecord(Integer idModel) {
        try {
            preQuery = connection.prepareStatement(selectQuery);
            preQuery.setInt(1, idModel);
            ResultSet data = preQuery.executeQuery();

            if (data.next()) {
                venta.setIdVenta(data.getInt("idVenta"));
                venta.setFecha(data.getDate("fecha"));
                venta.setPrecioTotal(data.getDouble("precioTotal"));
                venta.setIdCli(data.getInt("idCli"));
                venta.setIdVideojuego(data.getInt("idVideoJuego"));
            }

        } catch (SQLException ex) {
            System.out.println("Ha habido un error grave en la lectura: " + ex.getMessage());
        }

        return venta;
    }

    @Override
    public boolean updateRecord(Venta model, Integer idModel) {
        try{
            boolean isSuccesfully = false;
            preQuery = connection.prepareStatement(updateQuery);
            preQuery.setDate(1, java.sql.Date.valueOf(model.getFecha));
            preQuery.setDouble(2, model.getPrecioTotal());
            preQuery.setInt(3, model.getIdCli());
            preQuery.setInt(4, model.getIdVideojuego());
            preQuery.setInt(5, idModel);

            isSuccesfully = preQuery.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("Ha habido un error grave en la actualizacion: " + ex.getMessage());
        }
        
        return isSuccesfully;
    }

    @Override
    public boolean deleteRecord(Integer idModel) {
        try {
            boolean isSuccesfully = false;
            preQuery = connection.prepareStatement(deleteQuery);
            preQuery.setInt(1, idModel);

            isSuccesfully = preQuery.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.out.println("Ha habido un error grave en la eliminacion: " + ex.getMessage());
        }
        return isSuccesfully;
    }

    @Override
    public List<Venta> readRecords() {
        try  {
            List<Venta> ventas = new ArrayList<>();
            preQuery = connection.prepareStatement(selectAllQuery);
            ResultSet data = preQuery.executeQuery();

            while (data.next()) {
                ventas.add(new Venta(data.getInt("idVenta"), data.getDate("fecha"), data.getDouble("precioTotal"), data.getInt("idCli"), data.getInt("idVideoJuego")));
            }

        } catch (SQLException ex) {
            System.out.println("Ha habido un error grave en la lectura: " + ex.getMessage());
        }
        return ventas;
    }
}
