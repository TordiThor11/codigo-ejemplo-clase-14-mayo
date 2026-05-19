
import java.util.List;//estructura de datos ListaEnlazada, ArrayList, LinkedList, etc.

public class App {

    public static void main(String[] args) throws Exception {
        Libro draculaLibro = new Libro("Drácula", "Bram Stoker", 123456789, "Una novela gótica de terror y vampiros.");
        Libro frankensteinLibro = new Libro("Frankenstein", "Mary Shelley", 987654321);
        Libro elPrincipitoLibro = new Libro("El Principito", "Antoine de Saint-Exupéry", 111222333,
                "Una historia poética sobre la amistad y la vida.");

        Prestamo prestamo = new Prestamo("Juan gomez", 5);
        prestamo.reservarLibro(draculaLibro);
        prestamo.reservarLibro(frankensteinLibro);
        prestamo.reservarLibro(elPrincipitoLibro);

        prestamo.inicializarPrestamo();
    }
}
