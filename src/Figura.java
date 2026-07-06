// Clase abstracta Figura: representa una figura geometrica plana. Se declara abstracta porque no tiene sentido instanciar una figura sin forma concreta.

public abstract class Figura implements Forma {

    private String nombre;

    public Figura(String nombre) {
        // Se delega en el setter para reutilizar su validacion.
        setNombre(nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        // Se valida primero si el nombre esta vacio o nulo antes de asignarlo.
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la figura no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    @Override
    public void imprimirInformacion() {
        System.out.println(toString());
    }
}