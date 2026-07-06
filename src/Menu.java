import java.util.Scanner;

// Clase Menu: clase auxiliar de la interfaz de usuario. Presenta un menu de consola que permite operar sobre una Coleccion.
public class Menu {

    private Coleccion coleccion;
    private Scanner entrada;

    public Menu() {
        // Se crea una coleccion vacia y el lector de entrada que usara el menu
        // durante toda la sesion.
        this.coleccion = new Coleccion();
        this.entrada = new Scanner(System.in);
    }

    // Metodo principal: mantiene el menu activo en un ciclo hasta que el usuario
    // decida salir.
    public void iniciar() {
        int opcion;
        do {
            mostrarOpciones();
            // Se lee la opcion como entero validado para evitar que un texto no
            // numerico detenga el programa.
            opcion = leerEntero("Seleccione una opcion: ");
            ejecutarOpcion(opcion);
        } while (opcion != 0);
    }

    private void mostrarOpciones() {
        System.out.println();
        System.out.println("===== SISTEMA DE FORMAS =====");
        System.out.println("1. Agregar una figura");
        System.out.println("2. Agregar un cuerpo");
        System.out.println("3. Listar todas las figuras");
        System.out.println("4. Listar todos los cuerpos");
        System.out.println("5. Calcular area total");
        System.out.println("6. Calcular perimetro total");
        System.out.println("7. Calcular volumen total");
        System.out.println("0. Salir");
    }

    private void ejecutarOpcion(int opcion) {

        switch (opcion) {
            case 1:
                agregarFigura();
                break;
            case 2:
                agregarCuerpo();
                break;
            case 3:
                coleccion.listarFiguras();
                break;
            case 4:
                coleccion.listarCuerpos();
                break;
            case 5:
                System.out.printf("Area total de la coleccion: %.2f%n",
                        coleccion.calcularAreaTotal());
                break;
            case 6:
                System.out.printf("Perimetro total de la coleccion: %.2f%n",
                        coleccion.calcularPerimetroTotal());
                break;
            case 7:
                System.out.printf("Volumen total de la coleccion: %.2f%n",
                        coleccion.calcularVolumenTotal());
                break;
            case 0:
                System.out.println("Saliendo del sistema. Hasta pronto.");
                break;
            default:
                System.out.println("Opcion no valida. Intente de nuevo.");
        }
    }

    // --- Submenu de figuras ---

    private void agregarFigura() {
        System.out.println();
        System.out.println("--- Agregar figura ---");
        System.out.println("1. Circulo");
        System.out.println("2. Rectangulo");
        System.out.println("3. Cuadrado");
        System.out.println("4. Rombo");
        System.out.println("5. Triangulo");
        int tipo = leerEntero("Seleccione el tipo de figura: ");


        Figura figura = null;

        // Toda la creacion se envuelve en un try-catch asi un dato erroneo no detiene el programa, solo cancela esta operacion.
        try {
            switch (tipo) {
                case 1:
                    double radio = leerDouble("Ingrese el radio: ");
                    figura = new Circulo(radio);
                    break;
                case 2:
                    double largo = leerDouble("Ingrese el largo: ");
                    double alto = leerDouble("Ingrese el alto: ");
                    figura = new Rectangulo(largo, alto);
                    break;
                case 3:
                    double lado = leerDouble("Ingrese el lado: ");
                    figura = new Cuadrado(lado);
                    break;
                case 4:
                    double dMayor = leerDouble("Ingrese la diagonal mayor: ");
                    double dMenor = leerDouble("Ingrese la diagonal menor: ");
                    figura = new Rombo(dMayor, dMenor);
                    break;
                case 5:
                    double a = leerDouble("Ingrese el primer lado: ");
                    double b = leerDouble("Ingrese el segundo lado: ");
                    double c = leerDouble("Ingrese el tercer lado: ");
                    // Se delega en la fabrica: a partir de las medidas decide si el
                    // triangulo es equilatero, isosceles o escaleno.
                    figura = Triangulo.crear(a, b, c);
                    break;
                default:
                    System.out.println("Tipo de figura no valido.");
                    return;
            }

            coleccion.agregarFigura(figura);
            System.out.println("Figura agregada correctamente:");
            // Se imprime la figura recien creada. La llamada se resuelve sobre el
            // objeto real por ligado dinamico, mostrando su informacion concreta.
            figura.imprimirInformacion();

        } catch (IllegalArgumentException e) {
            // Se informa al usuario el motivo del rechazo sin caer el programa.
            System.out.println("No se pudo crear la figura: " + e.getMessage());
        }
    }

    // --- Submenu de cuerpos ---

    private void agregarCuerpo() {
        System.out.println();
        System.out.println("--- Agregar cuerpo ---");
        System.out.println("1. Cubo");
        System.out.println("2. Cilindro");
        System.out.println("3. Tetraedro");
        System.out.println("4. Esfera");
        int tipo = leerEntero("Seleccione el tipo de cuerpo: ");

        // Igual que con las figuras, se maneja el cuerpo por su tipo base para
        // aprovechar el ligado dinamico al agregarlo e imprimirlo.
        Cuerpo cuerpo = null;

        try {
            switch (tipo) {
                case 1:
                    double lado = leerDouble("Ingrese el lado: ");
                    cuerpo = new Cubo(lado);
                    break;
                case 2:
                    double radio = leerDouble("Ingrese el radio: ");
                    double altura = leerDouble("Ingrese la altura: ");
                    cuerpo = new Cilindro(radio, altura);
                    break;
                case 3:
                    double ladoTetra = leerDouble("Ingrese el lado: ");
                    cuerpo = new Tetraedro(ladoTetra);
                    break;
                case 4:
                    double radioEsfera = leerDouble("Ingrese el radio: ");
                    cuerpo = new Esfera(radioEsfera);
                    break;
                default:
                    System.out.println("Tipo de cuerpo no valido.");
                    return;
            }

            coleccion.agregarCuerpo(cuerpo);
            System.out.println("Cuerpo agregado correctamente:");
            cuerpo.imprimirInformacion();

        } catch (IllegalArgumentException e) {
            System.out.println("No se pudo crear el cuerpo: " + e.getMessage());
        }
    }

    // --- Metodos auxiliares de lectura ---

    private int leerEntero(String mensaje) {
        // Se repite la lectura hasta obtener un entero valido, evitando que una
        // entrada con letras interrumpa el programa.
        while (true) {
            System.out.print(mensaje);
            String linea = entrada.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un numero entero valido.");
            }
        }
    }

    private double leerDouble(String mensaje) {
        // Misma idea para los numeros decimales: se insiste hasta recibir un valor
        // numerico correcto.
        while (true) {
            System.out.print(mensaje);
            String linea = entrada.nextLine().trim();
            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un numero valido.");
            }
        }
    }
}