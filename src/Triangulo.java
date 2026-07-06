import java.util.Objects;

public abstract class Triangulo extends Figura {

    /* Tolerancia para comparar lados. No se comparan los double con == porque su
    representación interna puede arrastrar errores de redondeo en su
    lugar se verifica que la diferencia sea prácticamente nula.*/
    private static final double TOLERANCIA = 1e-9;

    private double ladoA;
    private double ladoB;
    private double ladoC;

    protected Triangulo(String nombre, double ladoA, double ladoB, double ladoC) {
        super(nombre);
        // Se validan los tres lados en conjunto, pues su validez depende de la
        // relacion entre ellos y no de cada uno por separado.
        validarLados(ladoA, ladoB, ladoC);
        this.ladoA = ladoA;
        this.ladoB = ladoB;
        this.ladoC = ladoC;
    }

    // Metodo de fabrica: a partir de tres medidas decide y construye el tipo de
    // triangulo correspondiente, segun cuantos lados resulten iguales.
    public static Triangulo crear(double a, double b, double c) {
        validarLados(a, b, c);

        boolean aIgualB = sonIguales(a, b);
        boolean bIgualC = sonIguales(b, c);
        boolean aIgualC = sonIguales(a, c);

        // Si los tres lados son iguales, se trata de un equilatero.
        if (aIgualB && bIgualC) {
            return new Equilatero(a);
        }
        // Si solo dos lados coinciden, es isosceles; se pasa el lado repetido y
        // la base (el lado distinto).
        if (aIgualB) {
            return new Isosceles(a, c);
        }
        if (bIgualC) {
            return new Isosceles(b, a);
        }
        if (aIgualC) {
            return new Isosceles(a, b);
        }
        // Si los tres lados son distintos, es un escaleno.
        return new Escaleno(a, b, c);
    }

    private static boolean sonIguales(double x, double y) {
        return Math.abs(x - y) < TOLERANCIA;
    }

    private static void validarLados(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Los lados deben ser mayores que cero.");
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Las medidas dadas no forman un triangulo valido.");
        }
    }

    public double getLadoA() {
        return ladoA;
    }

    public double getLadoB() {
        return ladoB;
    }

    public double getLadoC() {
        return ladoC;
    }

    @Override
    public double calcularPerimetro() {
        // El perimetro es simplemente la suma de los tres lados.
        return ladoA + ladoB + ladoC;
    }

    @Override
    public double calcularArea() {
        double semiperimetro = calcularPerimetro() / 2;
        return Math.sqrt(semiperimetro
                * (semiperimetro - ladoA)
                * (semiperimetro - ladoB)
                * (semiperimetro - ladoC));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Triangulo otro = (Triangulo) obj;
        return Double.compare(ladoA, otro.ladoA) == 0
                && Double.compare(ladoB, otro.ladoB) == 0
                && Double.compare(ladoC, otro.ladoC) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ladoA, ladoB, ladoC);
    }

    @Override
    public String toString() {
        return String.format(
                "%s — Lados: %.2f, %.2f, %.2f | Perimetro: %.2f | Area: %.2f",
                getNombre(), ladoA, ladoB, ladoC, calcularPerimetro(), calcularArea());
    }
}