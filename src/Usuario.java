import java.util.ArrayList;
import java.util.List;

public class Usuario extends Persosna {
    private List<Libro> librosPrestados;

    public Usuario(String nombre, String apellido, String id) {
        super(nombre, apellido, id);
        this.librosPrestados = new ArrayList<>();
    }

    public List<Libro> getLibrosPrestados() {
        return librosPrestados;
    }

    public boolean puedePrestar() {
        return librosPrestados.size() < 3;
    }

    public void agregarLibro(Libro libro) {
        librosPrestados.add(libro);
    }

    public void devolverLibro(Libro libro) {
        librosPrestados.remove(libro);
    }
}
