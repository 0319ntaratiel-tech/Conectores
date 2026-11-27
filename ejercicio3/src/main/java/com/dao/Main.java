package com.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.dao.daos.IDao;
import com.dao.factory.DaoFactory;
import com.dao.model.Cliente;
import com.dao.model.Venta;
import com.dao.model.Videojuego;

public class Main {

    public static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;
        boolean salir = false;

        while (!salir) {
            System.out.println("1. Gestión de videojuegos");
            System.out.println("2. Gestión de clientes");
            System.out.println("3. Gestión de ventas");
            System.out.println("0. Salir");

            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    menuVideojuego();
                    break;

                case 2:
                    menuCliente();
                    break;

                case 3:
                    menuVenta();
                    break;

                case 0:
                    salir = true;
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }

    }

    // SUBMENUS
    public static void menuCliente() {
        // Objeto para almacenar información
        Cliente c = new Cliente();

        // Obtenemos instancia del dao cliente
        IDao<Cliente, Integer> daoCliente = DaoFactory.getDao(DaoFactory.DaoType.CLIENTE);

        // Listas para almacenar registros de clientes
        List<Cliente> clientes = new ArrayList();

        int idCliente;
        int opcionC;
        boolean salirC = false;

        while (!salirC) {
            System.out.println("1. Listar clientes\r\n" +
                    "2. Buscar cliente por ID\r\n" +
                    "3. Añadir cliente\r\n" +
                    "4. Modificar cliente\r\n" +
                    "5. Eliminar cliente\r\n" +
                    "0. Volver\r\n" +
                    "");

            opcionC = teclado.nextInt();

            switch (opcionC) {
                case 1:
                    System.out.println("LISTA DE CLIENTES");
                    clientes.clear();

                    clientes = daoCliente.readRecords();

                    for (Cliente record : clientes) {
                        System.out.println(record.toString());
                    }
                    break;

                case 2:
                    System.out.println("BUSCAR CLIENTE POR ID");
                    System.out.println("Inserta el id del cliente que quieres buscar");
                    idCliente = teclado.nextInt();

                    

                    System.out.println(daoCliente.readRecord(idCliente));
                    break;

                case 3:
                    System.out.println("REGISTRAR CLIENTE");
                    System.out.println("Inserta el id del cliente: ");
                    c.setId(teclado.nextInt());
                    System.out.println("Inserta el nombre del cliente: ");
                    c.setNombre(teclado.next());
                    System.out.println("Telefono del cliente: ");
                    c.setTelefono(teclado.next());
                    System.out.println("DNI del cliente: ");
                    c.setDNI(teclado.next());
                    System.out.println(daoCliente.createRecord(c));
                    break;

                case 4:
                    System.out.println("MODIFICAR CLIENTE");
                    System.out.println("Id del cliente: ");
                    idCliente = teclado.nextInt();
                    c.setId(idCliente);
                    System.out.println("Nombre del cliente: ");
                    c.setNombre(teclado.next());
                    System.out.println("Telefono del cliente: ");
                    c.setTelefono(teclado.next());
                    System.out.println("DNI del cliente: ");
                    c.setDNI(teclado.next());
                    System.out.println(daoCliente.updateRecord(c, idCliente));
                    break;

                case 5:
                    System.out.println("ELIMINAR CLIENTE POR ID");
                    System.out.println("Inserta el id del cliente que quieres eliminar");
                    idCliente = teclado.nextInt();

                    System.out.println(daoCliente.deleteRecord(idCliente));
                    break;

                case 0:
                    salirC = true;
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Esa opcion no es valida");
                    break;
            }
        }
    }

    public static void menuVenta() {
        int opcionV;
        boolean salirV = false;
        // Objeto para almacenar información
        Venta v = new Venta();

        // Obtenemos instancia del dao venta
        IDao daoVenta = DaoFactory.getDao(DaoFactory.DaoType.VENTA);

        // Listas para almacenar registros de ventas
        List<Venta> ventas = new ArrayList();

        int idVenta;

        while (!salirV) {
            System.out.println("1. Listar ventas\r\n" +
                    "2. Buscar venta por ID\r\n" +
                    "3. Registrar venta\r\n" +
                    "4. Modificar venta\r\n" +
                    "5. Eliminar venta\r\n" +
                    "0. Volver\r\n" +
                    "");

            opcionV = teclado.nextInt();

            switch (opcionV) {
                case 1:
                    System.out.println("LISTA DE VENTAS");
                    ventas.clear();

                    ventas = daoVenta.readRecords();

                    for (Venta record : ventas) {
                        System.out.println(record.toString());
                    }
                    break;

                case 2:
                    System.out.println("BUSCAR VENTA POR ID");
                    System.out.println("Inserta el id de la venta que quieres buscar");
                    idVenta = teclado.nextInt();

                    

                    System.out.println(daoVenta.readRecord(idVenta));
                    break;

                case 3:
                    System.out.println("REGISTRAR VENTA");
                    System.out.println("Inserta el id de la venta: ");
                    v.setIdVenta(teclado.nextInt());
                    System.out.println("Inserta la fecha de la venta: ");
                    v.setFecha(teclado.next());
                    System.out.println("Precio: ");
                    v.setPrecioTotal(teclado.nextDouble());
                    System.out.println("Id del cliente: ");
                    v.setIdCli(teclado.nextInt());
                    System.out.println("Id del videojuego: ");
                    v.setIdVideojuego(teclado.nextInt());

                    System.out.println(daoVenta.createRecord(v));
                    break;

                case 4:
                    System.out.println("MODIFICAR VENTA");
                    System.out.println("Id de la venta: ");
                    idVenta = teclado.nextInt();
                    v.setFecha(teclado.next());
                    System.out.println("Precio: ");
                    v.setPrecioTotal(teclado.nextDouble());
                    System.out.println("Id del cliente: ");
                    v.setIdCli(teclado.nextInt());
                    System.out.println("Id del videojuego: ");
                    v.setIdVideojuego(teclado.nextInt());
                    System.out.println(daoVenta.updateRecord(v, idVenta));
                    break;

                case 5:
                    System.out.println("ELIMINAR VENTA POR ID");
                    System.out.println("Inserta el id de la venta que quieres eliminar");
                    idVenta = teclado.nextInt();

                    System.out.println(daoVenta.deleteRecord(idVenta));
                    break;

                case 0:
                    salirV = true;
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Esa opcion no es valida");
                    break;
            }
        }
    }

    public static void menuVideojuego() {
        // Objeto para almacenar información
        Videojuego vj = new Videojuego();
        // Obtenemos instancia del dao videojuego
        IDao daoVideojuego = DaoFactory.getDao(DaoFactory.DaoType.VIDEOJUEGO);

        // Listas para almacenar registros de videojuegos
        List<Videojuego> videojuegos = new ArrayList();
        int idVideojuego;

        int opcionVJ;
        boolean salirVJ = false;

        while (!salirVJ) {
            System.out.println("1. Listar videojuegos\r\n" +
                    "2. Buscar videojuego por ID\r\n" +
                    "3. Añadir videojuego\r\n" +
                    "4. Modificar videojuego\r\n" +
                    "5. Eliminar videojuego\r\n" +
                    "0. Volver\r\n" +
                    "");

            opcionVJ = teclado.nextInt();

            switch (opcionVJ) {
                case 1:
                    System.out.println("LISTA DE VIDEOJUEGOS");
                    videojuegos.clear();

                    videojuegos = daoVideojuego.readRecords();

                    for (Videojuego record : videojuegos) {
                        System.out.println(record.toString());
                    }
                    break;

                case 2:
                    System.out.println("BUSCAR VIDEOJUEGO POR ID");
                    System.out.println("Inserta el id del videojuego que quieres buscar");
                    idVideojuego = teclado.nextInt();

                    

                    System.out.println(daoVideojuego.readRecord(idVideojuego));
                    break;

                case 3:
                    System.out.println("REGISTRAR VIDEOJUEGO");
                    System.out.println("Inserta el id del videojuego: ");
                    vj.setIdVJ(teclado.nextInt());
                    System.out.println("Inserta el titulo del videojuego: ");
                    vj.setTitulo(teclado.next());
                    System.out.println("Genero: ");
                    vj.setGenero(teclado.next());
                    System.out.println("Precio: ");
                    vj.setPrecio(teclado.nextDouble());
                    System.out.println("Plataforma: ");
                    vj.setPlataforma(teclado.next());

                    System.out.println(daoVideojuego.createRecord(vj));
                    break;

                case 4:
                    System.out.println("MODIFICAR VIDEOJUEGO");
                    System.out.println("Id del videojuego: ");
                    idVideojuego = teclado.nextInt();
                    System.out.println("Inserta el titulo del videojuego: ");
                    vj.setTitulo(teclado.next());
                    System.out.println("Genero: ");
                    vj.setGenero(teclado.next());
                    System.out.println("Precio: ");
                    vj.setPrecio(teclado.nextDouble());
                    System.out.println("Plataforma: ");
                    vj.setPlataforma(teclado.next());
                    System.out.println(daoVideojuego.updateRecord(vj, idVideojuego));
                    break;

                case 5:
                    System.out.println("ELIMINAR VENTA POR ID");
                    System.out.println("Inserta el id del videojuego que quieres eliminar");
                    idVideojuego = teclado.nextInt();

                    System.out.println(daoVideojuego.deleteRecord(idVideojuego));
                    break;

                case 0:
                    salirVJ = true;
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Esa opcion no es valida");
                    break;
            }
        }
    }

}