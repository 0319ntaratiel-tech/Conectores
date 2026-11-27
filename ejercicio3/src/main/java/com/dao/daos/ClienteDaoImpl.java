package com.dao.daos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.dao.database.ConexionBD;
import com.dao.model.Cliente;

public class ClienteDaoImpl implements IDao<Cliente, Integer> {

    // declarar conexion para consultas
    private Connection connection;
    // sentencia preparada
    private PreparedStatement preQuery;

    // modelo
    private Cliente cliente;


    private final String createQuery = "INSERT INTO clientes (id, nombre, telefono, DNI) VALUES (?, ?, ?, ?)";
    private final String selectQuery = "SELECT * FROM clientes WHERE id= ?";
    private final String updateQuery = "UPDATE clientes SET nombre = ? , telefono = ?, DNI = ? WHERE (id = ?)";
    private final String deleteQuery = "DELETE FROM clientes WHERE (id = ?)";
    private final String selectAllQuery = "SELECT * FROM clientes";

    public ClienteDaoImpl() {
        connection = ConexionBD.getInstance().gConnection();
        cliente = new Cliente();
        
    }

    @Override
    public boolean createRecord(Cliente model) {

        try {
            boolean isSuccesfully = false;
            preQuery = connection.prepareStatement(createQuery);

            preQuery.setInt(1, model.getId());
            preQuery.setString(2, model.getNombre());
            preQuery.setString(3, model.getTelefono());
            preQuery.setString(4, model.getDNI());

            isSuccesfully = preQuery.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.out.println("Ha habido un error grave en la inserción: " + ex.getMessage());
        }
        return isSuccesfully;
    }

    @Override
    public Cliente readRecord(Integer idModel) {
        try {
            preQuery = connection.prepareStatement(selectQuery);

            preQuery.setInt(1, idModel);
            ResultSet data = preQuery.executeQuery();

            if (data.next()) {
                cliente.setId(data.getInt("id"));
                cliente.setNombre(data.getString("Nombre"));
                cliente.setTelefono(data.getString("Telefono"));
                cliente.setDNI(data.getString("DNI"));
            }

        } catch (SQLException ex) {
            System.out.println("Ha habido un error grave en la lectura: " + ex.getMessage());
        }

        return cliente;
    }

    @Override
    public boolean updateRecord(Cliente model, Integer idModel) {
        try {
            boolean isSuccesfully = false;
            preQuery = connection.prepareStatement(updateQuery);
            preQuery.setString(1, model.getNombre());
            preQuery.setString(2, model.getTelefono());
            preQuery.setString(3, model.getDNI());
            preQuery.setInt(4, idModel);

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
    public List<Cliente> readRecords() {
        List<Cliente> clientes = new ArrayList<>();

        try {
            preQuery = connection.prepareStatement(selectAllQuery);
            ResultSet data = preQuery.executeQuery();

            while (data.next()) {
                clientes.add(new Cliente(
                        data.getInt("id"),
                        data.getString("nombre"),
                        data.getString("telefono"),
                        data.getString("DNI")));
            }

        } catch (SQLException ex) {
            System.out.println("Error en la lectura: " + ex.getMessage());
        }

        return clientes;
    }

}
