package main.java.com.sqlite.conexion;

public class ConectorCliente {

    private static Connection connection;
    private static final String SQLITE = "jdbc:sqlite:C:/Sqlite/ejemplo.db";
    private static final String H2 = "jdbc:h2:C:/H2/ejemplo";
    private static final String APACHEDERBY = "jdbc:derby:C:/Apache/ejemplo;create=true";
    private static final String HSQLDB = "jdbc:hsqldb:file:C:/HSQLDB/ejemplo";

    public ConectorCliente(int opcion) {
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

    // Añadir cliente
    public static void añadirCliente(Cliente cliente) {
        String sql = "INSERT INTO clientes(id_cli,nombre,persona_contacto,tfno_contacto,CIF)"
                + "VALUES(?,?,?,?,?)";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setInt(1, cliente.getId_cli());
            pst.setString(2, cliente.getNombre());
            pst.setString(3, cliente.getPersonaContacto());
            pst.setString(4, cliente.getTlfContacto());
            pst.setString(5, cliente.getCIF());

            int fila = pst.executeUpdate();

            if (fila > 0) {
                System.out.println("Cliente añadido correctamente");
            } else {
                System.out.println("Ya existe un cliente con ese ID");
            }

        } catch (SQLException e) {
            System.out.println("ERROR " + e.getMessage());
        }

    }
    // Eliminar cliente

    public static void eliminarCliente(int id_cliente) {
        String sql = "DELETE FROM clientes WHERE id_cli=?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setInt(1, id_cliente);

            int fila = pst.executeUpdate();

            if (fila > 0) {
                System.out.println("Cliente eliminado correctamente");
            } else {
                System.out.println("No existe un cliente con ese ID");
            }

        } catch (SQLException e) {
            System.out.println("ERROR " + e.getMessage());
        }

    }

    // Actualizar cliente

    public static void actualizarCliente(Cliente cliente) {
        String sql = "UPDATE clientes set nombre=?,persona_contacto,tfno_contacto,CIF=? where id_cli=?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);

            pst.setString(1, cliente.getNombre());
            pst.setString(2, cliente.getPersonaContacto());
            pst.setString(3, cliente.getTlfContacto());
            pst.setString(4, cliente.getCIF());
            pst.setInt(5, cliente.getId_cli());

            int filas = pst.executeUpdate(); // Filas afectadas

            if (filas > 0) {
                System.out.println("Cliente actualizado correctamente");
            } else {
                System.out.println("Ya existe un cliente con ese ID");
            }

        } catch (SQLException e) {
            System.out.println("ERROR " + e.getMessage());
        }

    }

    // Buscar por id

    public static void buscarporID(int id_Cli) {
        String sql = "SELECT * FROM clientes WHERE id_Cli=?";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setInt(1, id_Cli);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getString("nombre") + " "
                                + rs.getString("persona_contacto") + " "
                                + rs.getString("tfno_contacto") + " "
                                + rs.getString("CIF"));
            }

        } catch (SQLException e) {
            System.out.println("ERROR " + e.getMessage());
        }

    }

    // Ver todos

    public static void selecionarTodos() {
        String sql = "SELECT * FROM clientes";

        try {

            PreparedStatement pst = connection.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            boolean encontrado = false;

            while (rs.next()) {
                encontrado = true;
                System.out.println(
                        rs.getInt("id_cli")
                                + rs.getString("nombre") + " "
                                + rs.getString("persona_contacto") + " "
                                + rs.getString("tfno_contacto") + " "
                                + rs.getString("CIF"));
            }
            if (!encontrado) {
                System.out.println("No hay clientes registrados");
            }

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