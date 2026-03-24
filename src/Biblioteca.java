import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Libro> libros;
    private List<Usuario> usuarios;

    public Biblioteca() {
        libros = new ArrayList<>();
        usuarios = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    // POLIMORFISMO (SOBRECARGA)
    public void buscarLibro(String titulo) {
        for (Libro libro : libros) {
            if (libro.titulo.equalsIgnoreCase(titulo)) {
                libro.mostrarInfo();
            }
        }
    }

    public void buscarLibro(String titulo, String autor) {
        for (Libro libro : libros) {
            if (libro.titulo.equalsIgnoreCase(titulo) &&
                    libro.autor.equalsIgnoreCase(autor)) {
                libro.mostrarInfo();
            }
        }
    }

    public void prestarLibro(Usuario usuario, Libro libro) {
        // VARIABLE LOCAL
        if (usuario.puedePrestar() && libro.isDisponible()) {
            libro.prestar();
            usuario.agregarLibro(libro);
            System.out.println("Libro prestado correctamente");
        } else {
            System.out.println("No se puede prestar el libro");
        }
    }

    public void devolverLibro(Usuario usuario, Libro libro) {
        libro.devolver();
        usuario.devolverLibro(libro);
        System.out.println("Libro devuelto correctamente");
    }
}
