import java.util.Objects;

// Clase Rombo: figura de cuatro lados iguales, definida por sus dos diagonales.
// A partir de ellas se derivan tanto su area como la longitud de su lado.
public class Rombo extends Figura {

    private double diagonalMayor;
    private double diagonalMenor;

    public Rombo(double diagonalMayor, double diagonalMenor) {
        super("Rombo");
        setDiagonalMayor(diagonalMayor);
        setDiagonalMenor(diagonalMenor);
    }

    public double getDiagonalMayor() {
        return diagonalMayor;
    }

    public void setDiagonalMayor(double diagonalMayor) {
        // Se valida que la diagonal sea positiva, pues no existe una diagonal de
        // longitud cero o negativa.
        if (diagonalMayor <= 0) {
            throw new IllegalArgumentException("La diagonal mayor debe ser mayor que cero.");
        }
        this.diagonalMayor = diagonalMayor;
    }

    public double getDiagonalMenor() {
        return diagonalMenor;
    }

    public void setDiagonalMenor(double diagonalMenor) {
        // Misma validacion de positividad para la segunda diagonal.
        if (diagonalMenor <= 0) {
            throw new IllegalArgumentException("La diagonal menor debe ser mayor que cero.");
        }
        this.diagonalMenor = diagonalMenor;
    }

    @Override
    public double calcularPerimetro() {
        double mitadMayor = diagonalMayor / 2;
        double mitadMenor = diagonalMenor / 2;
        double lado = Math.sqrt(mitadMayor * mitadMayor + mitadMenor * mitadMenor);
        return 4 * lado;
    }

    @Override
    public double calcularArea() {
        // El area del rombo es el semiproducto de sus diagonales.
        return (diagonalMayor * diagonalMenor) / 2;
    }

    @Override
    public boolean equals(Object obj) {
        // Dos rombos son iguales si coinciden en ambas diagonales.
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Rombo otro = (Rombo) obj;
        return Double.compare(diagonalMayor, otro.diagonalMayor) == 0
                && Double.compare(diagonalMenor, otro.diagonalMenor) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(diagonalMayor, diagonalMenor);
    }

    @Override
    public String toString() {
        return String.format(
                "%s — Diagonal mayor: %.2f | Diagonal menor: %.2f | Perimetro: %.2f | Area: %.2f",
                getNombre(), diagonalMayor, diagonalMenor, calcularPerimetro(), calcularArea());
    }
}