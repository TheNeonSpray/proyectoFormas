import java.util.Objects;

// Clase Cubo: cuerpo formado por seis caras cuadradas iguales. Por composicion
// contiene un Cuadrado (una cara) del cual deriva todas sus medidas.
public class Cubo extends Cuerpo {

    private Cuadrado cara;

    public Cubo(double lado) {
        super("Cubo");
        // Se construye la cara cuadrada que define al cubo; de ella se derivan
        // el area, el volumen y el perimetro.
        this.cara = new Cuadrado(lado);
    }

    public Cuadrado getCara() {
        return cara;
    }

    public double getLado() {
        // El lado del cubo es el lado de su cara cuadrada.
        return cara.getLado();
    }

    @Override
    public double calcularPerimetro() {
        // Un cubo tiene doce aristas. Como el perimetro de una cara suma cuatro
        // lados, las doce aristas equivalen a tres veces ese perimetro.
        return 3 * cara.calcularPerimetro();
    }

    @Override
    public double calcularArea() {
        // El area superficial del cubo es la suma de sus seis caras iguales.
        return 6 * cara.calcularArea();
    }

    @Override
    public double calcularVolumen() {
        // El volumen es el lado elevado al cubo.
        double lado = cara.getLado();
        return lado * lado * lado;
    }

    @Override
    public boolean equals(Object obj) {
        // Dos cubos son iguales si sus caras cuadradas son iguales.
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cubo otro = (Cubo) obj;
        return cara.equals(otro.cara);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cara);
    }

    @Override
    public String toString() {
        return String.format(
                "%s — Lado: %.2f | Perimetro: %.2f | Area: %.2f | Volumen: %.2f",
                getNombre(), getLado(), calcularPerimetro(), calcularArea(), calcularVolumen());
    }
}