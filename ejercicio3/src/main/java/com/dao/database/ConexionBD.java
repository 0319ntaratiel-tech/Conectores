package com.dao.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConexionBD {
    private static ConexionBD connectInstance;
    private Connection connection;


    private final String URL="jdbc:mysql://localhost:3306/tiendavideojuegos";

    private final String USER= "root";
    private final String PASSWORD= "root";

    private ConexionBD() {
        try {
            
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectado!");
        } catch (SQLException ex) {
            
            System.out.println(ex.getMessage());
        } 
    }
    
    //IMPLEMENTACION PATRON SINGLETON
    public static ConexionBD getInstance(){
        if(connectInstance == null){
            connectInstance = new ConexionBD();
        }
        return connectInstance;
    }

    public Connection  gConnection(){
        return connection;
    }


}
