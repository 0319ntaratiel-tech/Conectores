package main.java.com.sqlite.conexion;

public class ConectorEmpleado {

    private static Connection connection;
    private static final String SQLITE = "jdbc:sqlite:C:/Sqlite/ejemplo.db";
    private static final String H2 = "jdbc:h2:C:/H2/ejemplo";
    private static final String APACHEDERBY = "jdbc:derby:C:/Apache/ejemplo;create=true";
    private static final String HSQLDB = "jdbc:hsqldb:file:C:/HSQLDB/ejemplo";

    public ConectorEmpleado(int opcion) {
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

    // Insertar Empleado
    public static void insertarEmpleado(Empleado empleado) {

        String sql = "INSERT INTO empleado(id,id_departamento, id_proyecto, nombre, apellidos, DNI, salario) "
                + "VALUES (?, ?, ?, ?, ?, ?,?)";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setInt(1, empleado.getId());
            pst.setInt(2, empleado.getId_departamento());
            pst.setInt(3, empleado.getId_proyecto());
            pst.setString(4, empleado.getNombre());
            pst.setString(5, empleado.getApellidos());
            pst.setString(6, empleado.getDNI());
            pst.setDouble(7, empleado.getSalario());

            int fila = pst.executeUpdate(); // Filas afectadas
            if (fila > 0) {
                System.out.println("Empleado añadido correctamente");
            } else {
                System.out.println("Ya existe un empleado con ese ID");
            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // Eliminar empleado
    public static void eliminarEmpleado(int id) {

        String sql = "DELETE FROM empleado WHERE id=?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setInt(1, id);

            int filas = pst.executeUpdate(); // Filas afectadas

            if (filas > 0) {
                System.out.println("Empleado eliminado correctamente");
            } else {
                System.out.println("No existe un empleado con ese ID");
            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // Actualizar empleado
    public static void actualizarEmpleado(Empleado empleado) {

        String sql = "UPDATE empleado SET id_departamento = ? , id_proyecto =nombre = ?, apellidos = ?, DNI = ?, salario = ? WHERE id=?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setInt(1, empleado.getId_departamento());
            pst.setInt(2, empleado.getId_proyecto());
            pst.setString(3, empleado.getNombre());
            pst.setString(4, empleado.getApellidos());
            pst.setString(5, empleado.getDNI());
            pst.setDouble(6, empleado.getSalario());
            pst.setInt(7, empleado.getId());

            int filas = pst.executeUpdate(); // Filas afectadas
            if (filas > 0) {
                System.out.println("Empleado actualizado correctamente");
            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // Buscar por departamento
    public static void buscarID(int id_departamento) {

        String sql = "SELECT * FROM empleado WHERE id = ?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setInt(1, id_departamento);

            ResultSet rs = pst.executeQuery(); // Mostrar

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_departamento") + " "
                                + rs.getInt("id_proyecto") + " "
                                + rs.getString("nombre") + " "
                                + rs.getString("apellidos") + " "
                                + rs.getString("DNI") + " "
                                + rs.getDouble("salario"));
            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // Ver todos los empleados
    public static void visualizarEmpleados() {

        String sql = "SELECT * FROM empleado";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);
            ResultSet rs = pst.executeQuery(); // Mostrar

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " "
                                + rs.getInt("id_departamento") + " "
                                + rs.getInt("id_proyecto") + " "
                                + rs.getString("nombre") + " "
                                + rs.getString("apellidos") + " "
                                + rs.getString("DNI") + " "
                                + rs.getDouble("salario"));
            }

        } catch (SQLException e) {
            System.out.println("ERROR: " + e.getMessage());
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
