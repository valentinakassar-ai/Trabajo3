public class LibroDigital extends Libro {

    public LibroDigital(String titulo, String autor, String genero) {
        super(titulo, autor, genero);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("📱 Libro Digital: " + titulo + " - Autor: " + autor);
    }
}