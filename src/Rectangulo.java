import java.util.Objects;

// Clase Rectangulo: figura plana de cuatro lados rectos, definida por su largo
// y su alto. Hereda de Figura e implementa el calculo de su perimetro y area.
public class Rectangulo extends Figura {

    private double largo;
    private double alto;

    public Rectangulo(double largo, double alto) {
        // Se asigna el nombre por medio del constructor de Figura.
        super("Rectangulo");
        setLargo(largo);
        setAlto(alto);
    }

    // Se ofrece un segundo constructor para que las subclases puedan definir su
    // propio nombre (por ejemplo, el Cuadrado) sin duplicar la logica.
    protected Rectangulo(String nombre, double largo, double alto) {
        super(nombre);
        setLargo(largo);
        setAlto(alto);
    }

    public double getLargo() {
        return largo;
    }

    public void setLargo(double largo) {
        // Se valida que el largo sea positivo, pues una dimension nula o negativa
        // no representa una figura real.
        if (largo <= 0) {
            throw new IllegalArgumentException("El largo debe ser mayor que cero.");
        }
        this.largo = largo;
    }

    public double getAlto() {
        return alto;
    }

    public void setAlto(double alto) {
        // Se valida igualmente que el alto sea estrictamente positivo.
        if (alto <= 0) {
            throw new IllegalArgumentException("El alto debe ser mayor que cero.");
        }
        this.alto = alto;
    }

    @Override
    public double calcularPerimetro() {
        // El perimetro es la suma de los cuatro lados: dos largos y dos altos.
        return 2 * (largo + alto);
    }

    @Override
    public double calcularArea() {
        // El area de un rectangulo es el producto de su largo por su alto.
        return largo * alto;
    }

    @Override
    public boolean equals(Object obj) {
        // Se consideran iguales dos rectangulos con el mismo largo y alto. Se usa
        // getClass para que un Cuadrado nunca sea igual a un Rectangulo.
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Rectangulo otro = (Rectangulo) obj;
        return Double.compare(largo, otro.largo) == 0
                && Double.compare(alto, otro.alto) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(largo, alto);
    }

    @Override
    public String toString() {
        return String.format("%s — Largo: %.2f | Alto: %.2f | Perimetro: %.2f | Area: %.2f",
                getNombre(), largo, alto, calcularPerimetro(), calcularArea());
    }
}