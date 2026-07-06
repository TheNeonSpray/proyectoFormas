import java.util.Objects;

// Clase Cilindro: cuerpo formado por dos bases circulares y una superficie
// lateral. Por composición contiene un Circulo (la base) y un Rectángulo.
public class Cilindro extends Cuerpo {

    private Circulo base;
    private Rectangulo lateral;

    public Cilindro(double radio, double altura) {
        super("Cilindro");
        // Se construye la base circular con el radio dado.
        this.base = new Circulo(radio);
        // La superficie lateral, al desenrollarse, es un rectangulo cuyo largo es
        // la circunferencia de la base y cuyo alto es la altura del cilindro.
        this.lateral = new Rectangulo(base.calcularPerimetro(), altura);
    }

    public Circulo getBase() {
        return base;
    }

    public double getRadio() {
        // El radio del cilindro es el radio de su base circular.
        return base.getRadio();
    }

    public double getAltura() {
        // La altura es el alto del rectangulo que forma la superficie lateral.
        return lateral.getAlto();
    }

    @Override
    public double calcularPerimetro() {
        // El cilindro tiene dos bordes circulares iguales, por lo que su perimetro
        // es dos veces la circunferencia de la base.
        return 2 * base.calcularPerimetro();
    }

    @Override
    public double calcularArea() {
        // El area total es la suma de las dos bases circulares mas la superficie
        // lateral (el rectangulo desenrollado).
        return 2 * base.calcularArea() + lateral.calcularArea();
    }

    @Override
    public double calcularVolumen() {
        // El volumen es el area de la base por la altura.
        return base.calcularArea() * getAltura();
    }

    @Override
    public boolean equals(Object obj) {
        // Dos cilindros son iguales si coinciden su base y su superficie lateral,
        // lo que equivale a tener el mismo radio y la misma altura.
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cilindro otro = (Cilindro) obj;
        return base.equals(otro.base) && lateral.equals(otro.lateral);
    }

    @Override
    public int hashCode() {
        return Objects.hash(base, lateral);
    }

    @Override
    public String toString() {
        return String.format(
                "%s — Radio: %.2f | Altura: %.2f | Perimetro: %.2f | Area: %.2f | Volumen: %.2f",
                getNombre(), getRadio(), getAltura(),
                calcularPerimetro(), calcularArea(), calcularVolumen());
    }
}