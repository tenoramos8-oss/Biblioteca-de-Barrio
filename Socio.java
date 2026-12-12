
import java.util.ArrayList;
import java.util.List;

public class Socio {
    private int id;
    private String nombre;
    private List<Libro> librosPrestados;

    public Socio(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.librosPrestados = new ArrayList<>();
    }

    public void prestarLibro(Libro l) {
        librosPrestados.add(l);
    }

    public void listarLibros() {
        System.out.println("Libros de " + nombre + ":");
        for(Libro libro : librosPrestados) {
            System.out.println(libro);
        }
    }

    public int getId() { return id; }
}
