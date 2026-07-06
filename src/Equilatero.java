// Clase Equilatero: triangulo con sus tres lados iguales. Se construye con una sola medida, que se replica en los tres lados.
public class Equilatero extends Triangulo {

    public Equilatero(double lado) {
        // Se delega en Triangulo pasando el mismo valor como los tres lados.
        super("Triangulo equilatero", lado, lado, lado);
    }
}