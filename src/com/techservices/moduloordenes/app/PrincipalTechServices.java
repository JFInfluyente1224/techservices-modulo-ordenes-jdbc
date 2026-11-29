package com.techservices.moduloordenes.app;

import com.techservices.moduloordenes.config.ConexionBD;
import com.techservices.moduloordenes.dao.OrdenServicioDAO;
import com.techservices.moduloordenes.model.OrdenServicio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

/**
 * Clase principal del módulo de gestión de órdenes de servicio de TechServices.
 * Permite ejecutar y validar las operaciones CRUD conectadas vía JDBC.
 * 
 * @author Juan Felipe Castañeda Cortes
 * @version 1.0
 */
public class PrincipalTechServices {

    public static void main(String[] args) {
        OrdenServicioDAO ordenDAO = new OrdenServicioDAO();
        Scanner entrada = new Scanner(System.in);
        int opcionMenu = 0;

        System.out.println("====================================================================");
        System.out.println("   TECHSERVICES SOA - MÓDULO DE ÓRDENES DE SERVICIO (JDBC - MYSQL)  ");
        System.out.println("   Aprendiz: Juan Felipe Castañeda Cortes | SENA ADSO               ");
        System.out.println("====================================================================");

        do {
            System.out.println("
--- MENÚ DE OPERACIONES CRUD ---");
            System.out.println("1. Insertar nueva orden de servicio");
            System.out.println("2. Consultar todas las órdenes de servicio");
            System.out.println("3. Consultar orden por código");
            System.out.println("4. Actualizar orden de servicio");
            System.out.println("5. Eliminar orden de servicio");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            if (entrada.hasNextInt()) {
                opcionMenu = entrada.nextInt();
                entrada.nextLine();
            } else {
                System.out.println("Por favor, ingrese un número válido.");
                entrada.nextLine();
                continue;
            }

            switch (opcionMenu) {
                case 1:
                    System.out.print("Código de orden (ej. ORD-2026-004): ");
                    String codigo = entrada.nextLine();
                    System.out.print("Nombre del cliente: ");
                    String cliente = entrada.nextLine();
                    System.out.print("Servicio solicitado: ");
                    String servicio = entrada.nextLine();
                    System.out.print("Técnico asignado: ");
                    String tecnico = entrada.nextLine();
                    System.out.print("Estado inicial (PENDIENTE / EN PROCESO / FINALIZADO): ");
                    String estado = entrada.nextLine();
                    System.out.print("Valor estimado (ej. 250000.00): ");
                    BigDecimal valor = new BigDecimal(entrada.nextLine());

                    OrdenServicio nuevaOrden = new OrdenServicio(codigo, cliente, servicio, tecnico, estado, valor);
                    if (ordenDAO.insertarOrden(nuevaOrden)) {
                        System.out.println("[OK] Orden de servicio insertada exitosamente en MySQL.");
                    } else {
                        System.out.println("[ERROR] No se pudo insertar la orden.");
                    }
                    break;

                case 2:
                    List<OrdenServicio> listado = ordenDAO.listarOrdenes();
                    System.out.println("
--- LISTADO DE ÓRDENES REGISTRADAS (" + listado.size() + ") ---");
                    for (OrdenServicio item : listado) {
                        System.out.println(item.toString());
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el código de orden a buscar: ");
                    String codigoBuscar = entrada.nextLine();
                    OrdenServicio encontrada = ordenDAO.buscarOrdenPorCodigo(codigoBuscar);
                    if (encontrada != null) {
                        System.out.println("[ENCONTRADA] " + encontrada.toString());
                    } else {
                        System.out.println("[AVISO] No existe ninguna orden con el código: " + codigoBuscar);
                    }
                    break;

                case 4:
                    System.out.print("Ingrese el código de la orden a actualizar: ");
                    String codigoActualizar = entrada.nextLine();
                    OrdenServicio existente = ordenDAO.buscarOrdenPorCodigo(codigoActualizar);
                    if (existente != null) {
                        System.out.print("Nuevo cliente (" + existente.getClienteNombre() + "): ");
                        existente.setClienteNombre(entrada.nextLine());
                        System.out.print("Nuevo servicio (" + existente.getServicioSolicitado() + "): ");
                        existente.setServicioSolicitado(entrada.nextLine());
                        System.out.print("Nuevo técnico (" + existente.getTecnicoAsignado() + "): ");
                        existente.setTecnicoAsignado(entrada.nextLine());
                        System.out.print("Nuevo estado (" + existente.getEstado() + "): ");
                        existente.setEstado(entrada.nextLine());
                        System.out.print("Nuevo valor (" + existente.getValorEstimado() + "): ");
                        existente.setValorEstimado(new BigDecimal(entrada.nextLine()));

                        if (ordenDAO.actualizarOrden(existente)) {
                            System.out.println("[OK] Orden actualizada correctamente.");
                        } else {
                            System.out.println("[ERROR] Falló la actualización.");
                        }
                    } else {
                        System.out.println("[AVISO] Orden no encontrada.");
                    }
                    break;

                case 5:
                    System.out.print("Ingrese el código de la orden a eliminar: ");
                    String codigoEliminar = entrada.nextLine();
                    if (ordenDAO.eliminarOrden(codigoEliminar)) {
                        System.out.println("[OK] Orden eliminada correctamente de la base de datos.");
                    } else {
                        System.out.println("[ERROR] No se encontró o no se pudo eliminar la orden.");
                    }
                    break;

                case 6:
                    ConexionBD.cerrarConexion();
                    System.out.println("Conexión JDBC cerrada. Saliendo del módulo TechServices...");
                    break;

                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcionMenu != 6);

        entrada.close();
    }
}
