public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        Usuario u1 = new Usuario("Valentina", "Kassar", "123");
        Usuario u2 = new Usuario("Sofía", "Acuña", "456");

        Libro l1 = new LibroFisico("Cien años de soledad", "García Márquez", "Novela");
        Libro l2 = new LibroDigital("Java POO", "Autor X", "Tecnología");

        biblioteca.agregarUsuario(u1);
        biblioteca.agregarLibro(l1);
        biblioteca.agregarLibro(l2);

        biblioteca.prestarLibro(u1, l1);
        biblioteca.buscarLibro("Cien años de soledad");

        biblioteca.devolverLibro(u1, l1);
    }
}
