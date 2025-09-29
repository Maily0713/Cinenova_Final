import java.time.LocalDate;
import java.time.LocalTime;

public class Reserva {
    private int idReserva;
    private Cliente cliente;
    private Pelicula pelicula;
    private Asiento asiento;
    private LocalDate fecha;

    // Nuevos atributos
    private LocalTime hora;
    private double precioTotal;
    private String metodoPago;
    private String estado; // Pendiente, Confirmada, Cancelada
    private Sala sala;

    // Constructor vacío
    public Reserva() {}

    // Constructor con todos los atributos
    public Reserva(int idReserva, Cliente cliente, Pelicula pelicula, Asiento asiento, LocalDate fecha,
                   LocalTime hora, double precioTotal, String metodoPago, String estado, Sala sala) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.pelicula = pelicula;
        this.asiento = asiento;
        this.fecha = fecha;
        this.hora = hora;
        this.precioTotal = precioTotal;
        this.metodoPago = metodoPago;
        this.estado = estado;
        this.sala = sala;
    }

    // Getters y Setters
    public int getIdReserva() { return idReserva; }
    public void setIdReserva(int idReserva) { this.idReserva = idReserva; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Pelicula getPelicula() { return pelicula; }
    public void setPelicula(Pelicula pelicula) { this.pelicula = pelicula; }

    public Asiento getAsiento() { return asiento; }
    public void setAsiento(Asiento asiento) { this.asiento = asiento; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHora() { return hora; }
    public void setHora(LocalTime hora) { this.hora = hora; }

    public double getPrecioTotal() { return precioTotal; }
    public void setPrecioTotal(double precioTotal) { this.precioTotal = precioTotal; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Sala getSala() { return sala; }
    public void setSala(Sala sala) { this.sala = sala; }

    @Override
    public String toString() {
        return "📅 Reserva #" + idReserva +
                " | Cliente: " + cliente.getNombre() +
                " | Película: " + pelicula.getTitulo() +
                " | " + asiento.toString() +
                " | Sala: " + (sala != null ? sala.getNumero() : "N/A") +
                " | Fecha: " + fecha +
                " | Hora: " + (hora != null ? hora : "N/A") +
                " | Precio: $" + precioTotal +
                " | Pago: " + metodoPago +
                " | Estado: " + estado;
    }
}
