package colaTickets;

import ticket.Ticket;

public class ColaTickets {

    private NodoCola inicio;
    private NodoCola fin;

    // Constructor
    public ColaTickets() {

        inicio = null;
        fin = null;
    }

    // Encolar ticket
    public void encolar(Ticket ticket) {

        NodoCola nuevo = new NodoCola(ticket);

        if (inicio == null) {

            inicio = nuevo;
            fin = nuevo;

        } else {

            fin.setSiguiente(nuevo);
            fin = nuevo;
        }
    }

    // Desencolar ticket
    public Ticket desencolar() {

        if (inicio == null) {
            return null;
        }

        Ticket ticket = inicio.getTicket();

        inicio = inicio.getSiguiente();

        if (inicio == null) {
            fin = null;
        }

        return ticket;
    }

    // Ver primer ticket
    public Ticket verPrimero() {

        if (inicio == null) {
            return null;
        }

        return inicio.getTicket();
    }

    // Verificar si está vacía
    public boolean estaVacia() {
        return inicio == null;
    }
}