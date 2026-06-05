//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import colaTickets.ColaTickets;
import listaTickets.ListaTickets;
import ticket.Ticket;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ColaTickets cola = new ColaTickets();

        ListaTickets lista = new ListaTickets();

        int opcion;

        do {

            System.out.println("\n----- SISTEMA DE TICKETS -----");
            System.out.println("1. Crear ticket");
            System.out.println("2. Ver siguiente ticket");
            System.out.println("3. Resolver ticket");
            System.out.println("4. Buscar ticket resuelto");
            System.out.println("5. Mostrar tickets resueltos");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.println("\n--- CREAR TICKET ---");

                    System.out.print("Ingrese descripcion: ");
                    String descripcion = sc.nextLine();

                    System.out.print("Ingrese nombre completo: ");
                    String nombre = sc.nextLine();

                    System.out.print("Ingrese fecha de creacion: ");
                    String fecha = sc.nextLine();

                    Ticket ticket = new Ticket(descripcion, nombre, fecha);

                    cola.encolar(ticket);

                    System.out.println("\nTicket creado correctamente.");

                    break;

                case 2:

                    System.out.println("\n--- SIGUIENTE TICKET ---");

                    Ticket primero = cola.verPrimero();

                    if (primero == null) {

                        System.out.println("No hay tickets pendientes.");

                    } else {

                        System.out.println(primero);
                    }

                    break;

                case 3:

                    System.out.println("\n--- RESOLVER TICKET ---");

                    Ticket resuelto = cola.desencolar();

                    if (resuelto == null) {

                        System.out.println("No hay tickets pendientes.");

                    } else {

                        System.out.print("Ingrese fecha de resolucion: ");

                        String fechaResolucion = sc.nextLine();

                        resuelto.setFechaResolucion(fechaResolucion);

                        lista.agregarTicket(resuelto);

                        System.out.println("\nTicket resuelto correctamente.");
                    }

                    break;

                case 4:

                    System.out.println("\n--- BUSCAR TICKET ---");

                    System.out.print("Ingrese ID del ticket: ");

                    int id = sc.nextInt();

                    Ticket encontrado = lista.buscarTicket(id);

                    if (encontrado == null) {

                        System.out.println("El ticket aun esta pendiente.");

                    } else {

                        System.out.println(encontrado);
                    }

                    break;

                case 5:

                    System.out.println("\n=== TICKETS RESUELTOS ===");

                    lista.mostrarTickets();

                    break;

                case 6:

                    System.out.println("Saliendo del sistema...");
                    break;

                default:

                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 6);
    }
}