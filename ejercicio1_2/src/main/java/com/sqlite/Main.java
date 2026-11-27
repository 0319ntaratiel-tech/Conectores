package com.sqlite;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int opcion = 1;
        int crud = 0;

        while (opcion != 0) {
            System.out.println("MENU SQLITE");
            System.out.println("1.Gestionar Cliente");
            System.out.println("2.Gestionar Departamento");
            System.out.println("3.Gestionar Empleado");
            System.out.println("4.Gestionar Proyecto");
            System.out.println("0.Salir del Menu");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 0:
                    System.out.println("Saliendo del programa ... ");

                    break;
                case 1:
                    System.out.println("Elegir la base donde desea Gestionar clientes");
                    System.out.println("1.Sqlite");
                    System.out.println("2.H2");
                    System.out.println("3.Apache derby");
                    System.out.println("4.HSQLDB");
                    int base = teclado.nextInt();

                    ConectorCliente conC = new ConectorCliente(base);

                    System.out.println("1.Añadir Cliente");
                    System.out.println("2.Elimir Cliente");
                    System.out.println("3.Actualizar Cliente");
                    System.out.println("4.Buscar Cliente por ID ");
                    System.out.println("5.Mostrar todos los Clientes");
                    crud = teclado.nextInt();
                    switch (crud) {
                        case 1:
                            System.out.println("ID del cliente");
                            int id = teclado.nextInt();
                            System.out.println("Nombre del cliente");
                            String nombre = teclado.next();
                            System.out.println("Persona de contacto");
                            String personaContacto = teclado.next();
                            System.out.println("Telefono");
                            String telefono = teclado.next();
                            System.out.println("CIF");
                            String cif = teclado.next();

                            Cliente c1 = new Cliente(id, nombre, personaContacto, telefono, cif);
                            ConectorCliente.añadirCliente(c1);

                            break;
                        case 2:
                            System.out.println("Ingresar ID de cliente a eliminar");
                            int idC = teclado.nextInt();
                            ConectorCliente.eliminarCliente(idC);

                            break;
                        case 3:
                            System.out.println("Ingresar ID de cliente que desea actualizar");
                            int idCA = teclado.nextInt();
                            System.out.println("Nombre del cliente");
                            String nombreActualizado = teclado.next();
                            System.out.println("Persona de contacto");
                            String personaContactoActualizado = teclado.next();
                            System.out.println("Telefono");
                            String telefonoActualizado = teclado.next();
                            System.out.println("CIF");
                            String cifActualizado = teclado.next();
                            Cliente c2 = new Cliente(idCA, nombreActualizado, personaContactoActualizado,
                                    telefonoActualizado, cifActualizado);

                            break;
                        case 4:
                            System.out.println("Ingresar ID de cliente que desea ver");
                            int id2 = teclado.nextInt();
                            ConectorCliente.buscarporID(id2);

                            break;
                        case 5:
                            System.out.println("CLIENTES INGRESADOS");
                            ConectorCliente.selecionarTodos();

                            break;
                        default:
                            System.out.println("Opcion no correcta");
                    }
                    ConectorCliente.cerrarConexion();

                    break;
                case 2:
                    System.out.println("Elegir la base donde desea Gestionar Departamentos");
                    System.out.println("1.Sqlite");
                    System.out.println("2.H2");
                    System.out.println("3.Apache derby");
                    System.out.println("4.HSQLDB");
                    int base1 = teclado.nextInt();

                    ConectorDepartamento conD = new ConectorDepartamento(base1);

                    System.out.println("1.Añadir Departamento");
                    System.out.println("2.Elimir Departamento");
                    System.out.println("3.Actualizar Departamento");
                    System.out.println("4.Buscar Departamento por ID ");
                    System.out.println("5.Mostrar todos los Departamento");
                    crud = teclado.nextInt();

                    switch (crud) {
                        case 1:
                            System.out.println("ID del departamento");
                            int id = teclado.nextInt();
                            System.out.println("Nombre del departamento");
                            String nombre = teclado.next();
                            System.out.println("Ubicacion del departamento");
                            String loc = teclado.next();

                            Departamento dep = new Departamento(id, nombre, loc);
                            ConectorDepartamento.añadirDepartamento(dep);

                            break;
                        case 2:
                            System.out.println("Ingresar ID de departamento a eliminar");
                            int idD = teclado.nextInt();
                            ConectorDepartamento.eliminarDepartamento(idD);

                            break;
                        case 3:
                            System.out.println("Ingresar el ID del departamento que deseas actualizar");
                            int id1 = teclado.nextInt();
                            System.out.println("Nombre del departamento");
                            String nombre2 = teclado.next();
                            System.out.println("Ubicacion del departamento");
                            String loc3 = teclado.next();

                            Departamento dep1 = new Departamento(id1, nombre2, loc3);
                            ConectorDepartamento.actualizar(dep1);

                            break;
                        case 4:
                            System.out.println("Ingresar ID del departamento que desea ver");
                            int id3 = teclado.nextInt();
                            ConectorDepartamento.buscarporID(id3);

                            break;
                        case 5:
                            System.out.println("DEPARTAMENTOS INGRESADOS");
                            ConectorDepartamento.seleccionarTodos();
                            break;
                        default:
                            System.out.println("Opcion no correcta");
                    }
                    ConectorDepartamento.cerrarConexion();

                    break;
                case 3:
                    System.out.println("Elegir la base donde desea Gestionar Empleados");
                    System.out.println("1.Sqlite");
                    System.out.println("2.H2");
                    System.out.println("3.Apache derby");
                    System.out.println("4.HSQLDB");
                    int base3 = teclado.nextInt();

                    ConectorEmpleado conE = new ConectorEmpleado(base3);

                    System.out.println("1.Añadir Empleado");
                    System.out.println("2.Elimir Empleado");
                    System.out.println("3.Actualizar Empleado");
                    System.out.println("4.Buscar Empleado por ID ");
                    System.out.println("5.Mostrar todos los Empleado");
                    crud = teclado.nextInt();

                    switch (crud) {
                        case 1:
                            System.out.println("ID del Empleado");
                            int id = teclado.nextInt();
                            System.out.println("ID del departamento");
                            int idDep = teclado.nextInt();
                            System.out.println("ID del proyecto");
                            int idPro = teclado.nextInt();
                            System.out.println("Nombre del empleado ");
                            String nombre = teclado.next();
                            System.out.println("Apellidos del empleado ");
                            String apellidos = teclado.next();
                            System.out.println("DNI del empleado ");
                            String DNI = teclado.next();
                            System.out.println("Salario del empleado ");
                            Double salario = teclado.nextDouble();

                            Empleado e1 = new Empleado(id, idDep, idPro, nombre, apellidos, DNI, salario);
                            ConectorEmpleado.insertarEmpleado(e1);

                            break;
                        case 2:
                            System.out.println("Ingresar ID del empleado a eliminar");
                            int idE = teclado.nextInt();
                            ConectorEmpleado.eliminarEmpleado(idE);

                            break;
                        case 3:
                            System.out.println("Ingresar el ID del empleado que deseas actualizar");
                            int id1 = teclado.nextInt();
                            System.out.println("ID del departamento");
                            int idDep1 = teclado.nextInt();
                            System.out.println("ID del proyecto");
                            int idPro1 = teclado.nextInt();
                            System.out.println("Nombre del empleado ");
                            String nombre1 = teclado.next();
                            System.out.println("Apellidos del empleado ");
                            String apellidos1 = teclado.next();
                            System.out.println("DNI del empleado ");
                            String DNI1 = teclado.next();
                            System.out.println("Salario del empleado ");
                            Double salario1 = teclado.nextDouble();

                            Empleado e2 = new Empleado(id1, idDep1, idPro1, nombre1, apellidos1, DNI1, salario1);
                            ConectorEmpleado.actualizarEmpleado(e2);

                            break;
                        case 4:
                            System.out.println("Ingresar ID del empleado que desea ver");
                            int id3 = teclado.nextInt();
                            ConectorEmpleado.buscarID(id3);

                            break;
                        case 5:
                            System.out.println("EMPLADOS INGRESADOS");
                            ConectorEmpleado.visualizarEmpleados();
                            break;
                        default:
                            System.out.println("Opcion no correcta");
                    }
                    ConectorEmpleado.cerrarConexion();

                    break;
                case 4:
                    System.out.println("Elegir la base donde desea Gestionar Proyectos");
                    System.out.println("1.Sqlite");
                    System.out.println("2.H2");
                    System.out.println("3.Apache derby");
                    System.out.println("4.HSQLDB");
                    int base4 = teclado.nextInt();

                    ConectorProyecto conP = new ConectorProyecto(base4);

                    System.out.println("1.Añadir Proyecto");
                    System.out.println("2.Elimir Proyecto");
                    System.out.println("3.Actualizar Proyecto");
                    System.out.println("4.Buscar Proyecto por ID ");
                    System.out.println("5.Mostrar todos los Proyecto");
                    crud = teclado.nextInt();

                    switch (crud) {
                        case 1:
                            System.out.println("ID del proyecto");
                            int id = teclado.nextInt();
                            System.out.println("Nombre del proyecto");
                            String nombre = teclado.next();
                            System.out.println("Ubicacion del proyecto");
                            String loc = teclado.next();
                            System.out.println("ID del cliente");
                            int idC = teclado.nextInt();

                            Proyecto p1 = new Proyecto(id, nombre, loc, idC);
                            ConectorProyecto.insertarProyecto(p1);

                            break;
                        case 2:
                            System.out.println("Ingresar ID del proyecto a eliminar");
                            int idD = teclado.nextInt();
                            ConectorProyecto.eliminarProyetco(idD);

                            break;
                        case 3:
                            System.out.println("Ingresar el ID del proyecto que deseas actualizar");
                            int id1 = teclado.nextInt();
                            System.out.println("Nombre del proyecto");
                            String nombre1 = teclado.next();
                            System.out.println("Ubicacion del proyecto");
                            String loc1 = teclado.next();
                            System.out.println("ID del cliente");
                            int idC1 = teclado.nextInt();

                            Proyecto p2 = new Proyecto(id1, nombre1, loc1, idC1);
                            ConectorProyecto.actualizarProyecto(p2);

                            break;
                        case 4:
                            System.out.println("Ingresar ID del proyecto que desea ver");
                            int id3 = teclado.nextInt();
                            ConectorProyecto.buscarID(id3);

                            break;
                        case 5:
                            System.out.println("PROYECTOS INGRESADOS");
                            ConectorProyecto.verProyetco();
                            break;
                        default:
                            System.out.println("Opcion no correcta");
                    }
                    ConectorProyecto.cerrarConexion();

                    break;
                default:
                    System.out.println("Opcion no encontrada");
            }

        }

    }
}