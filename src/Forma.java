// Interfaz Forma: define el contrato común que toda forma del sistema debe cumplir, sin importar si es una figura plana o un cuerpo solido.
public interface Forma {
    double calcularPerimetro();
    double calcularArea();
    void imprimirInformacion();
}