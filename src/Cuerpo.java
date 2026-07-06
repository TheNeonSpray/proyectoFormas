// Clase abstracta Cuerpo: representa un cuerpo solido del sistema. Se declara abstracta porque no existe un cuerpo "generico", solo cubos, cilindros, etc.

public abstract class Cuerpo implements Forma {

    private String nombre;

    public Cuerpo(String nombre) {
        // Se delega en el setter para reutilizar su validacion.
        setNombre(nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        // Se valida primero si el nombre esta vacio o nulo antes de asignarlo.
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cuerpo no puede estar vacio.");
        }
        this.nombre = nombre;
    }

    // Metodo propio de los cuerpos: cada subclase aporta su formula de volumen.
    public abstract double calcularVolumen();

    @Override
    public void imprimirInformacion() {
        System.out.println(toString());
    }
}