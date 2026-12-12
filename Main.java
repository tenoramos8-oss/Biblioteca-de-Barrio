

public class Main {
    public static void main(String[] args) {
        Biblioteca biblio = new Biblioteca();

        biblio.agregarLibro(new Libro(1, "El Principito", "Saint-Exupéry"));
        biblio.agregarLibro(new Libro(2, "Cien años de soledad", "García Márquez"));

        biblio.agregarSocio(new Socio(1, "María"));

        biblio.listarDisponibles();
        biblio.prestarLibro(1, 1);

        Socio maria = biblio.buscarSocio(1);
        maria.listarLibros();

        biblio.listarDisponibles();
    }
}
