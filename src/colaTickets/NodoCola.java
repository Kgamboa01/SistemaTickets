package colaTickets;

import ticket.Ticket;

public class NodoCola {

    private Ticket ticket;
    private NodoCola siguiente;

    // Constructor
    public NodoCola(Ticket ticket) {

        this.ticket = ticket;
        this.siguiente = null;
    }

    // Getters y Setters

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public NodoCola getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoCola siguiente) {
        this.siguiente = siguiente;
    }
}