package listaTickets;

import ticket.Ticket;

public class ListaTickets {

    private Nodo inicio;

    // Constructor
    public ListaTickets() {
        inicio = null;
    }

    // Agregar ticket al final
    public void agregarTicket(Ticket ticket) {

        Nodo nuevo = new Nodo(ticket);

        if (inicio == null) {

            inicio = nuevo;

        } else {

            Nodo aux = inicio;

            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }

            aux.setSiguiente(nuevo);
        }
    }

    // Buscar ticket por ID
    public Ticket buscarTicket(int id) {

        Nodo aux = inicio;

        while (aux != null) {

            if (aux.getTicket().getId() == id) {
                return aux.getTicket();
            }

            aux = aux.getSiguiente();
        }

        return null;
    }

    // Mostrar tickets
    public void mostrarTickets() {

        Nodo aux = inicio;

        if (aux == null) {
            System.out.println("No hay tickets resueltos.");
        }

        while (aux != null) {

            System.out.println(aux.getTicket());

            aux = aux.getSiguiente();
        }
    }
}