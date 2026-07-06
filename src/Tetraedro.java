import java.util.Objects;

// Clase Tetraedro: cuerpo formado por cuatro caras triangulares equilateras
// iguales. Por composicion contiene un Equilatero (una cara) del cual deriva
// sus medidas.
public class Tetraedro extends Cuerpo {

    private Equilatero cara;

    public Tetraedro(double lado) {
        super("Tetraedro");
        // Se construye la cara equilatera que define al tetraedro.
        this.cara = new Equilatero(lado);
    }

    public Equilatero getCara() {
        return cara;
    }

    public double getLado() {
        // Todos los lados son iguales; se toma cualquiera de la cara equilatera.
        return cara.getLadoA();
    }

    @Override
    public double calcularPerimetro() {
        // Un tetraedro tiene seis aristas. Como el perimetro de una cara suma sus
        // tres lados, las seis aristas equivalen a dos veces ese perimetro.
        return 2 * cara.calcularPerimetro();
    }

    @Override
    public double calcularArea() {
        // El area superficial es la suma de las cuatro caras equilateras iguales.
        return 4 * cara.calcularArea();
    }

    @Override
    public double calcularVolumen() {
        // El volumen del tetraedro regular es el lado al cubo dividido entre seis
        // veces la raiz de dos.
        double lado = getLado();
        return (lado * lado * lado) / (6 * Math.sqrt(2));
    }

    @Override
    public boolean equals(Object obj) {
        // Dos tetraedros son iguales si sus caras equilateras son iguales.
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Tetraedro otro = (Tetraedro) obj;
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