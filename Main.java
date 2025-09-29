import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== CLIENTES =====");
        Cliente c1 = new Cliente();
        c1.setNombre("Ana Torres");
        c1.setDocumento("12345");
        c1.setCorreo("ana@mail.com");
        c1.setTelefono("3001234567");
        c1.setDireccion("Calle 10 #20-30");
        c1.setEdad(28);
        c1.setGenero("Femenino");
        c1.setEsFrecuente(true);

        Cliente c2 = new Cliente("Luis Gómez", "67890", "luis@mail.com", "3019876543",
                "Carrera 15 #40-22", 35, "Masculino", false);
        System.out.println(c1);
        System.out.println(c2);

        System.out.println("\n===== PELÍCULAS (2 requeridas) =====");
        Pelicula p1 = new Pelicula();
        p1.setTitulo("Dragón Ball Super: Broly");
        p1.setGenero("Anime");
        p1.setDuracion(120);
        p1.setCreador("Akira Toriyama");
        p1.setFechaEstreno("2018-12-14");

        Pelicula p2 = new Pelicula("Ted 2", "Comedia", 115, "Seth MacFarlane", "2015-06-26");
        System.out.println(p1);
        System.out.println(p2);

        System.out.println("\n===== CATÁLOGO COMPLETO DE PELÍCULAS =====");
        Pelicula[] peliculas = {
            new Pelicula("Dragón Ball Super: Héroe", "Anime", 100, "Akira Toriyama", "2022-08-18"),
            new Pelicula("Dragón Ball Super: Broly", "Anime", 120, "Akira Toriyama", "2018-12-14"),
            new Pelicula("Ted 2", "Comedia", 115, "Seth MacFarlane", "2015-06-26"),
            new Pelicula("El Conjuro 4", "Terror", 130, "James Wan", "2023-10-01"),
            new Pelicula("Son como niños", "Comedia", 102, "Dennis Dugan", "2010-06-25"),
            new Pelicula("Jumanji", "Aventura", 119, "Jake Kasdan", "2017-12-20"),
            new Pelicula("Avengers: Era de Ultron", "Acción", 141, "Joss Whedon", "2015-05-01"),
            new Pelicula("Spiderman: Multiverso", "Animación", 117, "Peter Ramsey", "2018-12-14"),
            new Pelicula("Avengers: Doom", "Acción", 150, "Kevin Feige", "2026-05-02"),
            new Pelicula("Superman vs Batman", "Acción", 152, "Zack Snyder", "2016-03-25")
        };
        for (Pelicula p : peliculas) {
            System.out.println(p);
        }

        System.out.println("\n===== SALAS =====");
        Sala s1 = new Sala();
        s1.setNumero(1);
        s1.setCapacidad(150);
        s1.setTipo("2D");
        s1.setUbicacion("Primer piso");
        s1.setPantalla("LED");
        s1.setSonido("Dolby");
        s1.setAccesible(true);
        s1.setClimatizada(true);

        Sala s2 = new Sala(2, 200, "3D", "Segundo piso", "IMAX", "Surround", true, false);
        System.out.println(s1);
        System.out.println(s2);

        System.out.println("\n===== ASIENTOS =====");
        Asiento a1 = new Asiento();
        a1.setFila("A");
        a1.setNumero(10);
        a1.setEsVIP(true);
        a1.setPrecio(25000);
        a1.setDisponible(true);
        a1.setTipoMaterial("Cuero");
        a1.setEsReclinable(true);
        a1.setColor("Rojo");

        Asiento a2 = new Asiento("B", 5, false, 15000, true, "Tela", false, "Azul");
        System.out.println(a1);
        System.out.println(a2);

        System.out.println("\n===== RESERVAS =====");
        Reserva r1 = new Reserva();
        r1.setIdReserva(1);
        r1.setCliente(c1);
        r1.setPelicula(p1);
        r1.setAsiento(a1);
        r1.setFecha(LocalDate.of(2023, 5, 20));
        r1.setHora(LocalTime.of(18, 30));
        r1.setPrecioTotal(25000);
        r1.setMetodoPago("Tarjeta");
        r1.setEstado("Confirmada");
        r1.setSala(s1);

        Reserva r2 = new Reserva(2, c2, p2, a2, LocalDate.of(2023, 5, 21),
                LocalTime.of(20, 0), 15000, "Efectivo", "Pendiente", s2);
        System.out.println(r1);
        System.out.println(r2);
    }
}
