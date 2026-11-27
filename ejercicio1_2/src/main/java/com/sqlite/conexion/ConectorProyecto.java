package main.java.com.sqlite.conexion;

public class ConectorProyecto {

    private static Connection connection;
    private static final String SQLITE = "jdbc:sqlite:C:/Sqlite/ejemplo.db";
    private static final String H2 = "jdbc:h2:C:/H2/ejemplo";
    private static final String APACHEDERBY = "jdbc:derby:C:/Apache/ejemplo;create=true";
    private static final String HSQLDB = "jdbc:hsqldb:file:C:/HSQLDB/ejemplo";

    public ConectorProyecto(int opcion) {
        if (opcion == 1) {
            try {
                connection = DriverManager.getConnection(SQLITE);
            } catch (SQLException ex) {
                System.getLogger(ConectorCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        } else if (opcion == 2) {
            try {
                connection = DriverManager.getConnection(H2);
            } catch (SQLException ex) {
                System.getLogger(ConectorCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

        } else if (opcion == 3) {

            try {
                connection = DriverManager.getConnection(APACHEDERBY);
            } catch (SQLException ex) {
                System.getLogger(ConectorCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        } else if (opcion == 4) {

            try {
                connection = DriverManager.getConnection(HSQLDB);
            } catch (SQLException ex) {
                System.getLogger(ConectorCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        } else {
            System.out.println("opcion no valida");

        }

    }

    // Insertar proyecto

    public static void insertarProyecto(Proyecto proyecto) {
        String sql = "INSERT INTO proyecto (id,nombre,ubicacion,id_cliente)"
                + "VALUES (?,?,?,?)";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setInt(1, proyecto.getId_proyecto());
            pst.setString(2, proyecto.getNombre());
            pst.setString(3, proyecto.getUbicacion());
            pst.setInt(4, proyecto.getCliente());

            int fila = pst.executeUpdate();// filas afectada

            if (fila > 0) {
                System.out.println("Proyecto añadido correctamente");
            } else {
                System.out.println("Ya existe un proyecto con ese ID");
            }

        } catch (SQLException e) {

            System.out.println("ERRO" + e.getMessage());
        }

    }

    // Eliminar proyecto
    public static void eliminarProyetco(int id_proyecto) {

        String sql = "DELETE FROM proyecto WHERE id=?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setInt(1, id_proyecto);

            int fila = pst.executeUpdate();// filas afectadas

            if (fila > 0) {
                System.out.println("Proyecto eliminado correctamente");
            } else {
                System.out.println("No existe un proyecto con ese ID");
            }

        } catch (SQLException e) {
            System.out.println("ERROR" + e);
        }

    }

    // Actualizar proyecto

    public static void actualizarProyecto(Proyecto proyecto) {
        String sql = "UPDATE proyecto SET nombre=?,ubicacion=?,id_cliente=? WHERE id=?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setString(1, proyecto.getNombre());
            pst.setString(2, proyecto.getUbicacion());
            pst.setInt(3, proyecto.getCliente());
            pst.setInt(4, proyecto.getId_proyecto());

            int filas = pst.executeUpdate(); // Filas afectadas

            if (filas > 0) {
                System.out.println("Proyecto actualizado correctamente");
            } else {
                System.out.println("No existe un proyecto con ese ID");
            }

        } catch (SQLException e) {

            System.out.println("ERROR " + e.getMessage());

        }

    }

    // Buscar por id de proyecto

    public static void buscarID(int id_proyecto) {
        String sql = "SELECT * FROM proyecto WHERE id=?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setInt(1, id_proyecto);

            ResultSet rs = pst.executeQuery(); // Mostrar

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " "
                                + rs.getString("nombre") + " "
                                + rs.getString("ubicacion") + " "
                                + rs.getInt("id_cliente"));
            }

        } catch (SQLException e) {
            System.out.println("ERROR" + e.getMessage());
        }

    }

    // Ver todo los proyecto

    public static void verProyetco() {

        String sql = "SELECT * FROM proyecto";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                System.out.println(

                        rs.getInt("id") + " "
                                + rs.getString("nombre") + " "
                                + rs.getString("ubicacion") + " "
                                + rs.getInt("id_cliente"));
            }

        } catch (SQLException e) {

            System.out.println("ERROR" + e.getMessage());
        }

    }

    public static void cerrarConexion() {

        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Conexión cerrada correctamente");
            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

}
