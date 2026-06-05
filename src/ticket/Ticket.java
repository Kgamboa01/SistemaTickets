package ticket;

public class Ticket {

    private static int cantidad = 1;

    private int id;
    private String descripcion;
    private String nombreCompleto;
    private String fechaCreacion;
    private String fechaResolucion;

    // Constructor
    public Ticket(String descripcion, String nombreCompleto, String fechaCreacion) {

        this.id = cantidad;
        cantidad++;

        this.descripcion = descripcion;
        this.nombreCompleto = nombreCompleto;
        this.fechaCreacion = fechaCreacion;

        this.fechaResolucion = null;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public String getFechaResolucion() {
        return fechaResolucion;
    }

    public void setFechaResolucion(String fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    @Override
    public String toString() {
        return "\nTicket #" + id +
                "\nDescripcion: " + descripcion +
                "\nUsuario: " + nombreCompleto +
                "\nFecha Creacion: " + fechaCreacion +
                "\nFecha Resolucion: " + fechaResolucion;
    }
}
