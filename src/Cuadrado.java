// Clase Cuadrado: caso particular de Rectangulo en el que los cuatro lados son iguales. Hereda de Rectangulo y reutiliza sus calculos de perimetro y area.
public class Cuadrado extends Rectangulo {

    public Cuadrado(double lado) {
        // Se construye como un rectangulo cuyo largo y alto son el mismo valor,
        // dando su propio nombre a la figura.
        super("Cuadrado", lado, lado);
    }

    public double getLado() {
        // El lado del cuadrado equivale a cualquiera de sus dimensiones; se toma
        // el largo heredado.
        return getLargo();
    }

    public void setLado(double lado) {
        // Se actualizan ambas dimensiones a la vez para conservar la igualdad de
        // los lados, que es lo que define al cuadrado.
        super.setLargo(lado);
        super.setAlto(lado);
    }

    @Override
    public void setLargo(double largo) {
        // Se redefine el setter heredado: cambiar el largo obliga a igualar el
        // alto, de modo que el cuadrado nunca pierda su invariante (largo = alto).
        setLado(largo);
    }

    @Override
    public void setAlto(double alto) {
        // Por la misma razon, cambiar el alto iguala tambien el largo.
        setLado(alto);
    }

    @Override
    public String toString() {
        // Se redefine la salida para mostrar un unico "Lado" en vez de largo y
        // alto repetidos, que para un cuadrado resultarian redundantes.
        return String.format("%s — Lado: %.2f | Perimetro: %.2f | Area: %.2f",
                getNombre(), getLado(), calcularPerimetro(), calcularArea());
    }
}