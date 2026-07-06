// Clase Escaleno: triangulo con sus tres lados de distinta medida.
public class Escaleno extends Triangulo {

    public Escaleno(double ladoA, double ladoB, double ladoC) {
        // Se delega en Triangulo pasando las tres medidas tal cual.
        super("Triangulo escaleno", ladoA, ladoB, ladoC);
    }
}