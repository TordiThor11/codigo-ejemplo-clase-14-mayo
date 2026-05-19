
import java.util.ArrayList;
import java.util.List;

public class Prestamo {

    private List<Libro> libros;
    private String socio;
    private int duracion; // en dias

    public Prestamo(String socio, int duracion) {
        this.libros = new ArrayList<Libro>();
        this.socio = socio;
        this.duracion = duracion;
    }

    public Prestamo(List<Libro> libros, String socio, int duracion) {
        this.libros = libros;
        this.socio = socio;
        this.duracion = duracion;
    }

    public void reservarLibro(Libro libro) {
        if (excedeMaximoLibros()) {
            System.out.println("No se puede agregar más libros al préstamo.");
        } else {
            libro.reservar(); // Reservamos el libro antes de agregarlo al préstamo
            this.libros.add(libro);
        }
    }

    public void inicializarPrestamo() {

        System.out.println("se inicializa el préstamo para el socio: " + this.socio);
        System.out.println("Los libros son: " + libros.size() + "...");

        // El for se lee como "para cada libro en la lista de libros, haz lo
        // siguiente..."
        for (Libro libro : libros) {

            libro.prestar(); // se presta el libro
            System.out.println("Libro prestado: " + libro.getTitulo());
        }
    }

    private boolean excedeMaximoLibros() {
        return this.libros.size() >= 5; // El préstamo no puede contener más de 5 libros
    }
}
