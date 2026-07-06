import java.util.ArrayList;
import java.util.List;

// Clase Coleccion: clase principal del sistema. Aloja las figuras planas y los cuerpos solidos instanciados en el programa.
public class Coleccion {

    private List<Figura> figuras;
    private List<Cuerpo> cuerpos;

    public Coleccion() {
        // Se inicializan ambas listas vacias para que la coleccion pueda recibir
        // elementos desde el primer momento sin riesgo de referencias nulas.
        this.figuras = new ArrayList<>();
        this.cuerpos = new ArrayList<>();
    }

    public void agregarFigura(Figura figura) {
        // Se valida que la figura no sea nula antes de almacenarla, para no
        // ensuciar la coleccion con referencias vacias.
        if (figura == null) {
            throw new IllegalArgumentException("No se puede agregar una figura nula.");
        }
        figuras.add(figura);
    }

    public void agregarCuerpo(Cuerpo cuerpo) {
        // Misma validacion de no nulidad para los cuerpos.
        if (cuerpo == null) {
            throw new IllegalArgumentException("No se puede agregar un cuerpo nulo.");
        }
        cuerpos.add(cuerpo);
    }

    public List<Figura> getFiguras() {
        // Se devuelve una copia de la lista para proteger el encapsulamiento: asi
        // nadie puede modificar la coleccion interna por fuera de sus metodos.
        return new ArrayList<>(figuras);
    }

    public List<Cuerpo> getCuerpos() {
        // Por la misma razon se entrega una copia de la lista de cuerpos.
        return new ArrayList<>(cuerpos);
    }

    public void listarFiguras() {
        // Se avisa cuando no hay figuras, en lugar de mostrar una lista vacia sin
        // explicacion.
        if (figuras.isEmpty()) {
            System.out.println("No hay figuras registradas en la coleccion.");
            return;
        }
        System.out.println("--- Figuras de la coleccion ---");
        // Se recorre la lista y cada figura imprime su propia informacion mediante
        // ligado dinamico (cada subclase aporta su toString).
        for (Figura figura : figuras) {
            figura.imprimirInformacion();
        }
    }

    public void listarCuerpos() {
        // Se avisa igualmente cuando no hay cuerpos registrados.
        if (cuerpos.isEmpty()) {
            System.out.println("No hay cuerpos registrados en la coleccion.");
            return;
        }
        System.out.println("--- Cuerpos de la coleccion ---");
        for (Cuerpo cuerpo : cuerpos) {
            cuerpo.imprimirInformacion();
        }
    }

    public double calcularPerimetroTotal() {
        // El perimetro total suma el de todas las formas, sean figuras o cuerpos,
        // pues ambas cumplen el contrato Forma y saben calcular su perimetro.
        double total = 0;
        for (Figura figura : figuras) {
            total += figura.calcularPerimetro();
        }
        for (Cuerpo cuerpo : cuerpos) {
            total += cuerpo.calcularPerimetro();
        }
        return total;
    }

    public double calcularAreaTotal() {
        // De igual forma, el area total reune el area de figuras y cuerpos.
        double total = 0;
        for (Figura figura : figuras) {
            total += figura.calcularArea();
        }
        for (Cuerpo cuerpo : cuerpos) {
            total += cuerpo.calcularArea();
        }
        return total;
    }

    public double calcularVolumenTotal() {
        // El volumen total solo recorre los cuerpos, pues las figuras planas
        // carecen de volumen por definicion.
        double total = 0;
        for (Cuerpo cuerpo : cuerpos) {
            total += cuerpo.calcularVolumen();
        }
        return total;
    }

    @Override
    public String toString() {
        // Se ofrece un resumen legible de cuantas figuras y cuerpos contiene la
        // coleccion en un momento dado.
        return String.format("Coleccion — Figuras: %d | Cuerpos: %d",
                figuras.size(), cuerpos.size());
    }
}