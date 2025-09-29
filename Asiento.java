public class Asiento {
    private String fila;
    private int numero;
    private boolean esVIP;

    // Nuevos atributos
    private double precio;
    private boolean ocupado;
    private String material;
    private String color;
    private boolean reclinable;

    // Constructor vacío
    public Asiento() {}

    // Constructor con todos los atributos
    public Asiento(String fila, int numero, boolean esVIP,
                   double precio, boolean ocupado,
                   String material, String color, boolean reclinable) {
        this.fila = fila;
        this.numero = numero;
        this.esVIP = esVIP;
        this.precio = precio;
        this.ocupado = ocupado;
        this.material = material;
        this.color = color;
        this.reclinable = reclinable;
    }

    // Getters y Setters
    public String getFila() { return fila; }
    public void setFila(String fila) { this.fila = fila; }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public boolean isEsVIP() { return esVIP; }
    public void setEsVIP(boolean esVIP) { this.esVIP = esVIP; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public boolean isOcupado() { return ocupado; }
    public void setOcupado(boolean ocupado) { this.ocupado = ocupado; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public boolean isReclinable() { return reclinable; }
    public void setReclinable(boolean reclinable) { this.reclinable = reclinable; }

    @Override
    public String toString() {
        return "🪑 Asiento: " + fila + numero +
                (esVIP ? " (VIP)" : " (Normal)") +
                " | Precio: $" + precio +
                " | Estado: " + (ocupado ? "Ocupado" : "Libre") +
                " | Material: " + material +
                " | Color: " + color +
                " | Reclinable: " + (reclinable ? "Sí" : "No");
    }
}
