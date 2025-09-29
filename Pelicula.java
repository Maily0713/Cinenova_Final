public class Pelicula {
    private String titulo;
    private String genero;
    private int duracion;
    private String creador;
    private String fechaEstreno;

    // Nuevos atributos
    private String clasificacionEdad;
    private String idioma;
    private String paisOrigen;
    private double calificacion;
    private String sinopsis;

    // Constructor vacío
    public Pelicula() {}

    // Constructor con parámetros (todos los atributos)
    public Pelicula(String titulo, String genero, int duracion, String creador, String fechaEstreno,
                    String clasificacionEdad, String idioma, String paisOrigen, double calificacion, String sinopsis) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.creador = creador;
        this.fechaEstreno = fechaEstreno;
        this.clasificacionEdad = clasificacionEdad;
        this.idioma = idioma;
        this.paisOrigen = paisOrigen;
        this.calificacion = calificacion;
        this.sinopsis = sinopsis;
    }

    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }

    public String getCreador() { return creador; }
    public void setCreador(String creador) { this.creador = creador; }

    public String getFechaEstreno() { return fechaEstreno; }
    public void setFechaEstreno(String fechaEstreno) { this.fechaEstreno = fechaEstreno; }

    public String getClasificacionEdad() { return clasificacionEdad; }
    public void setClasificacionEdad(String clasificacionEdad) { this.clasificacionEdad = clasificacionEdad; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public String getPaisOrigen() { return paisOrigen; }
    public void setPaisOrigen(String paisOrigen) { this.paisOrigen = paisOrigen; }

    public double getCalificacion() { return calificacion; }
    public void setCalificacion(double calificacion) { this.calificacion = calificacion; }

    public String getSinopsis() { return sinopsis; }
    public void setSinopsis(String sinopsis) { this.sinopsis = sinopsis; }

    @Override
    public String toString() {
        return "🎬 Película: " + titulo +
                " | Género: " + genero +
                " | Duración: " + duracion + " min" +
                " | Creador: " + creador +
                " | Estreno: " + fechaEstreno +
                " | Clasificación: " + clasificacionEdad +
                " | Idioma: " + idioma +
                " | País: " + paisOrigen +
                " | Calificación: " + calificacion +
                "⭐ | Sinopsis: " + sinopsis;
    }
}
