// Clase Isosceles: triangulo con dos lados iguales y una base distinta. Se
// construye con la medida de los lados iguales y la de la base.
public class Isosceles extends Triangulo {

    public Isosceles(double ladosIguales, double base) {
        // Se delega en Triangulo colocando dos veces el lado repetido y una la base.
        super("Triangulo isosceles", ladosIguales, ladosIguales, base);
    }
}