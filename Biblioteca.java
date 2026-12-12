

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Libro> librosDisponibles;
    private List<Socio> socios;

    public Biblioteca() {
        librosDisponibles = new ArrayList<>();
        socios = new ArrayList<>();
    }

    public void agregarLibro(Libro l) {
        librosDisponibles.add(l);
    }

    public void agregarSocio(Socio s) {
        socios.add(s);
    }

    public Libro buscarLibro(int id) {
        for(Libro l : librosDisponibles) {
            if(l.getId() == id) return l;
        }
        return null;
    }

    public Socio buscarSocio(int id) {
        for(Socio s : socios) {
            if(s.getId() == id) return s;
        }
        return null;
    }

    public void prestarLibro(int idLibro, int idSocio) {
        Libro libro = buscarLibro(idLibro);
        Socio socio = buscarSocio(idSocio);

        if(libro != null && socio != null) {
            librosDisponibles.remove(libro);
            socio.prestarLibro(libro);
            System.out.println("✅ Préstamo realizado!");
        } else {
            System.out.println("❌ No se pudo prestar");
        }
    }

    public void listarDisponibles() {
        System.out.println("\n📚 Libros disponibles:");
        for(Libro l : librosDisponibles) {
            System.out.println(l);
        }
    }
}
