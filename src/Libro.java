public abstract class Libro {
    protected String titulo;
    protected String autor;
    protected String genero;
    protected boolean disponible;

    public Libro(String titulo, String autor, String genero) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.disponible = true;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void prestar() {
        disponible = false;
    }

    public void devolver() {
        disponible = true;
    }

    // MÉTODO ABSTRACTO (OBLIGA A LAS SUBCLASES)
    public abstract void mostrarInfo();
}