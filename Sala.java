public class Sala {
    private int numero;
    private int capacidad;
    private String tipo;

    // Nuevos atributos
    private String ubicacion;
    private boolean disponible;
    private String pantalla;
    private String sonido;
    private boolean accesible;

    // Constructor vacío
    public Sala() {}

    // Constructor con todos los atributos
    public Sala(int numero, int capacidad, String tipo,
                String ubicacion, boolean disponible,
                String pantalla, String sonido, boolean accesible) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.tipo = tipo;
        this.ubicacion = ubicacion;
        this.disponible = disponible;
        this.pantalla = pantalla;
        this.sonido = sonido;
        this.accesible = accesible;
    }

    // Getters y Setters
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    public String getPantalla() { return pantalla; }
    public void setPantalla(String pantalla) { this.pantalla = pantalla; }

    public String getSonido() { return sonido; }
    public void setSonido(String sonido) { this.sonido = sonido; }

    public boolean isAccesible() { return accesible; }
    public void setAccesible(boolean accesible) { this.accesible = accesible; }

    @Override
    public String toString() {
        return "🏛️ Sala: " + numero +
                " | Capacidad: " + capacidad +
                " | Tipo: " + tipo +
                " | Ubicación: " + ubicacion +
                " | Disponible: " + (disponible ? "Sí" : "No") +
                " | Pantalla: " + pantalla +
                " | Sonido: " + sonido +
                " | Accesible: " + (accesible ? "Sí" : "No");
    }
}
