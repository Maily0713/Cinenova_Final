public class Cliente {
    private String nombre;
    private String documento;
    private String correo;

    // Nuevos atributos
    private String telefono;
    private String direccion;
    private int edad;
    private String genero;
    private String membresia;

    // Constructor vacío
    public Cliente() {}

    // Constructor con parámetros (todos los atributos)
    public Cliente(String nombre, String documento, String correo,
                   String telefono, String direccion, int edad, String genero, String membresia) {
        this.nombre = nombre;
        this.documento = documento;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
        this.edad = edad;
        this.genero = genero;
        this.membresia = membresia;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getMembresia() { return membresia; }
    public void setMembresia(String membresia) { this.membresia = membresia; }

    @Override
    public String toString() {
        return "👤 Cliente: " + nombre +
                " | Documento: " + documento +
                " | Correo: " + correo +
                " | Teléfono: " + telefono +
                " | Dirección: " + direccion +
                " | Edad: " + edad +
                " | Género: " + genero +
                " | Membresía: " + membresia;
    }
}
