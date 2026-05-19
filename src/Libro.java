
public class Libro {

    // Atributos de la clase Libro
    private String titulo;
    private String autor;
    private int isbn;

    // Usamos el enum EstadoLibro para representar el estado del libro
    private EstadoLibro estadoLibro;

    // el atributo descripcion es opcional, por lo que se puede incluir o no en el
    // constructor de la clase Libro.
    private String descripcion;

    // Constructores de la clase Libro
    public Libro(String titulo, String autor, int isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.estadoLibro = EstadoLibro.DISPONIBLE; // Inicialmente, el libro está disponible
    }

    public Libro(String titulo, String autor, int isbn, String descripcion) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.estadoLibro = EstadoLibro.DISPONIBLE; // Inicialmente, el libro está disponible
        this.descripcion = descripcion;
    }

    // Métodos de la clase Libro
    public void reservar() {
        if (estaDisponible()) {
            this.estadoLibro = EstadoLibro.RESERVADO; // El libro se reserva
        } else {
            System.out.println("El libro no está disponible para reservar.");
        }
    }

    private boolean estaDisponible() {
        return this.estadoLibro == EstadoLibro.DISPONIBLE; // El libro está disponible
    }

    public String getTitulo() {
        return this.titulo;
    }

    public void prestar() {
        // para que el libro se pueda prestar, primero debe estar reservado, por lo que
        // verificamos el estado del libro antes de cambiarlo a prestado.
        if (this.estadoLibro != EstadoLibro.RESERVADO) {
            System.out.println("El libro debe estar reservado.");
            return;
        }
        this.estadoLibro = EstadoLibro.PRESTADO; // El libro se presta
    }

}