import java.util.Objects;

// Clase Esfera: cuerpo solido definido directamente por su radio. Es la unica excepcion del sistema, pues no se compone de figuras planas.
public class Esfera extends Cuerpo {

    private double radio;

    public Esfera(double radio) {
        super("Esfera");
        setRadio(radio);
    }

    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        // Se valida que el radio sea estrictamente positivo, pues una medida nula
        // o negativa no representa un cuerpo real.
        if (radio <= 0) {
            throw new IllegalArgumentException("El radio debe ser mayor que cero.");
        }
        this.radio = radio;
    }

    @Override
    public double calcularPerimetro() {
        // La esfera no tiene aristas, por lo que se adopta como perimetro la
        // longitud de su circunferencia maxima: 2 * pi * r.
        return 2 * Math.PI * radio;
    }

    @Override
    public double calcularArea() {
        // El area superficial de la esfera es 4 * pi * r al cuadrado.
        return 4 * Math.PI * radio * radio;
    }

    @Override
    public double calcularVolumen() {
        // El volumen de la esfera es cuatro tercios de pi por el radio al cubo.
        return (4.0 / 3.0) * Math.PI * radio * radio * radio;
    }

    @Override
    public boolean equals(Object obj) {
        // Dos esferas son iguales si tienen el mismo radio.
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Esfera otra = (Esfera) obj;
        return Double.compare(radio, otra.radio) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(radio);
    }

    @Override
    public String toString() {
        return String.format(
                "%s — Radio: %.2f | Perimetro: %.2f | Area: %.2f | Volumen: %.2f",
                getNombre(), radio, calcularPerimetro(), calcularArea(), calcularVolumen());
    }
}