package main.java.com.sqlite.conexion;

public class ConectorDepartamento {

    private static Connection connection;
    private static final String SQLITE = "jdbc:sqlite:C:/Sqlite/ejemplo.db";
    private static final String H2 = "jdbc:h2:C:/H2/ejemplo";
    private static final String APACHEDERBY = "jdbc:derby:C:/Apache/ejemplo;create=true";
    private static final String HSQLDB = "jdbc:hsqldb:file:C:/HSQLDB/ejemplo";

    public ConectorDepartamento(int opcion) {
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

    // Añadir departamento
    public static void añadirDepartamento(Departamento departamento) {
        String sql = "INSERT INTO departamentos(dept_no,dnombre,loc)" +
                "VALUES (?,?,?)";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setInt(1, departamento.getId_depar());
            pst.setString(2, departamento.getNombre());
            pst.setString(3, departamento.getUbicacion());
            int fila = pst.executeUpdate();

            if (fila > 0) {
                System.out.println("Departamento añadido correctamente");
            } else {
                System.out.println("Ya existe un departamento con ese ID");
            }
            connection.close();

        } catch (SQLException e) {
            System.out.println("ERROR " + e.getMessage());
        }

    }
    // Eliminar departamento

    public static void eliminarDepartamento(int id_departamento) {
        String sql = "DELETE FROM departamentos WHERE dept_no=?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setInt(1, id_departamento);

            int fila = pst.executeUpdate();

            if (fila > 0) {
                System.out.println("Departamento eliminado correctamente");
            } else {
                System.out.println("No existe un departamento con ese ID");
            }
            connection.close();

        } catch (SQLException e) {
            System.out.println("ERROR " + e.getMessage());
        }

    }

    // Actualizar departamento

    public static void actualizar(Departamento departamento) {
        String sql = "UPDATE departamentos SET dnombre=?,loc=? WHERE dept_no=? ";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setString(1, departamento.getNombre());
            pst.setString(2, departamento.getUbicacion());
            pst.setInt(3, departamento.getId_depar());

            int filas = pst.executeUpdate();
            if (filas > 0) {
                System.out.println("Departamento actualizado correctamente");
            } else {
                System.out.println("No existe un departamento con ese ID");
            }
            connection.close();

        } catch (SQLException e) {
            System.out.println("ERROR " + e.getMessage());
        }

    }

    // Buscar por id

    public static void buscarporID(int id_depar) {
        String sql = "SELECT * FROM departamentos WHERE dept_no=?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setInt(1, id_depar);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getString("dnombre") + " "
                                + rs.getString("loc"));
            }
            connection.close();
        } catch (SQLException e) {
            System.out.println("ERROR " + e.getMessage());
        }

    }

    // Ver todos

    public static void seleccionarTodos() {
        String sql = "SELECT * FROM departamentos";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            boolean encontrado = false;

            while (rs.next()) {
                encontrado = true;

                System.out.println(
                        rs.getInt("dept_no")
                                + rs.getString("dnombre") + " "
                                + rs.getString("loc"));
            }
            if (!encontrado) {
                System.out.println("No hay departamentos registrados");
            }
            connection.close();

        } catch (SQLException e) {
            System.out.println("ERROR " + e.getMessage());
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