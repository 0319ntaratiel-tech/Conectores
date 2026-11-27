package com.dao.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.dao.database.ConexionBD;
import com.dao.model.Videojuego;
import com.sqlite.modelos.Cliente;

public class VideoJuegoDaoImpl implements IDao<Videojuego, Integer> {
    // declarar conexion para consultas
    private Connection connection;

    private PreparedStatement preQuery;

    // modelo
    private Videojuego videoJuego;
   

    private final String createQuery = "INSERT INTO videojuego (idVJ, titulo, genero, precio, plataforma) VALUES (?, ?, ? ,?, ?)";
    private final String selectQuery = "SELECT * FROM videojuego WHERE idVJ= ?;";
    private final String updateQuery = "UPDATE videojuego SET titulo = ? , genero = ?, precio = ? , plataforma = ? WHERE (idVJ = ?);";
    private final String deleteQuery = "DELETE FROM videojuego WHERE (idVJ = ?);";
    private final String selectAllQuery = "SELECT * FROM videojuego;";

    public VideoJuegoDaoImpl() {
        connection = ConexionBD.getInstance().gConnection();
        videoJuego = new Videojuego();
        
    }

    @Override
    public boolean createRecord(Videojuego model) {

        try {
            boolean isSuccesfully = false;
            preQuery = connection.prepareStatement(createQuery);

            preQuery.setInt(1, model.getIdVJ());
            preQuery.setString(2, model.getTitulo());
            preQuery.setString(3, model.getGenero());
            preQuery.setDouble(4, model.getPrecio());
            preQuery.setString(5, model.getPlataforma());

            isSuccesfully = preQuery.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Ha habido un error grave en la inserción: " + ex.getMessage());
        }
        return isSuccesfully;
    }

    @Override
    public Videojuego readRecord(Integer idModel) {
        try {
            preQuery = connection.prepareStatement(selectQuery);
            preQuery.setInt(1, idModel);

            ResultSet data = preQuery.executeQuery();

            if (data.next()) {
                videoJuego = new Videojuego(
                        data.getInt("idVJ"),
                        data.getString("titulo"),
                        data.getString("genero"),
                        data.getDouble("precio"),
                        data.getString("plataforma"));
            }

        } catch (SQLException ex) {
            System.out.println("Error en la lectura: " + ex.getMessage());
        }

        return videoJuego;
    }

    @Override
    public boolean updateRecord(Videojuego model, Integer idModel) {
        try {
            boolean isSuccesfully = false;
            preQuery = connection.prepareStatement(updateQuery);

            preQuery.setString(1, model.getTitulo());
            preQuery.setString(2, model.getGenero());
            preQuery.setDouble(3, model.getPrecio());
            preQuery.setString(4, model.getPlataforma());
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
    public List<Videojuego> readRecords() {
        try {
            List<Videojuego> videoJuegos = new ArrayList<>();
            preQuery = connection.prepareStatement(selectAllQuery);

            ResultSet data = preQuery.executeQuery();

            while (data.next()) {
                videoJuegos.add(new Videojuego(data.getInt("idVJ"), data.getString("titulo"), data.getString("genero"),
                        data.getDouble("precio"), data.getString("plataforma")));
            }

        } catch (SQLException ex) {
            System.out.println("Ha habido un error grave en la lectura: " + ex.getMessage());
        }
        return videoJuegos;
    }

}
