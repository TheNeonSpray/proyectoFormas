import java.util.Objects;

// Clase Circulo: figura plana definida por su radio. Hereda de Figura e implementa el calculo del perimetro (circunferencia) y del area propios.
public class Circulo extends Figura {

    private double radio;

    public Circulo(double radio) {
        // Se invoca el constructor de Figura para asignar el nombre de la figura.
        super("Circulo");
        setRadio(radio);
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        // Se valida que el radio sea estrictamente positivo, pues una medida
        // nula o negativa no representa una figura real.
        if (radio <= 0) {
            throw new IllegalArgumentException("El radio debe ser mayor que cero.");
        }
        this.radio = radio;
    }

    @Override
    public double calcularPerimetro() {
        // El perimetro del circulo es la longitud de la circunferencia: 2 * pi * r.
        return 2 * Math.PI * radio;
    }

    @Override
    public double calcularArea() {
        // El area del circulo es pi * r al cuadrado.
        return Math.PI * radio * radio;
    }

    @Override
    public boolean equals(Object obj) {
        // Se consideran iguales dos circulos si tienen el mismo radio.
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Circulo otro = (Circulo) obj;
        return Double.compare(radio, otro.radio) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(radio);
    }

    @Override
    public String toString() {
        // Se arma una representacion legible con radio, perimetro y area.
        return String.format("%s — Radio: %.2f | Perimetro: %.2f | Area: %.2f",
                getNombre(), radio, calcularPerimetro(), calcularArea());
    }
}