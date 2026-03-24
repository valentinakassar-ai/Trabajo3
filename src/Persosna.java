public abstract class Persosna {
    protected String nombre;
    protected String apellido;
    protected String id;

    public Persosna(String nombre, String apellido, String id) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
}