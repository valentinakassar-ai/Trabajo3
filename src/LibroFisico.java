public class LibroFisico extends Libro {

    public LibroFisico(String titulo, String autor, String genero) {
        super(titulo, autor, genero);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("📚 Libro Físico: " + titulo + " - Autor: " + autor);
    }
}