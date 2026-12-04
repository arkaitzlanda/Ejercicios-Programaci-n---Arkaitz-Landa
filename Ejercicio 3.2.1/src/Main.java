import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);

    public static void main(String[] args) {

        ArrayList<Double> numeros = new ArrayList<>();

        System.out.println("INTRODUCCION DE NUMEROS");

        boolean continuar = true;

        while (continuar) {

            double numero = leerDouble("Introduce un numero real: ");

            numeros.add(numero);

            continuar = leerSiNo("¿Quieres introducir otro numero? (s/n): ");
        }

        char opcion = ' ';

        while (opcion != 'j') {

            mostrarMenu();

            opcion = leerOpcion();

            switch (opcion) {

                case 'a':
                    mostrarMaximoMinimo(numeros);
                    break;

                case 'b':
                    buscarNumero(numeros);
                    break;

                case 'c':
                    buscarYBorrar(numeros);
                    break;

                case 'd':
                    convertirArray(numeros);
                    break;

                case 'e':
                    mostrarCantidad(numeros);
                    break;

                case 'f':
                    insertarFinal(numeros);
                    break;

                case 'g':
                    insertarPosicion(numeros);
                    break;

                case 'h':
                    borrarPosicion(numeros);
                    break;

                case 'i':
                    calcularSumaMedia(numeros);
                    break;

                case 'j':
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }
        }

        teclado.close();
    }

    public static void mostrarMenu() {

        System.out.println("\n========== MENU ==========");
        System.out.println("a) Mostrar valor maximo y minimo");
        System.out.println("b) Buscar un numero");
        System.out.println("c) Buscar y borrar un numero");
        System.out.println("d) Convertir ArrayList en array");
        System.out.println("e) Mostrar numero de elementos");
        System.out.println("f) Insertar elemento al final");
        System.out.println("g) Insertar elemento en una posicion");
        System.out.println("h) Borrar elemento de una posicion");
        System.out.println("i) Calcular suma y media");
        System.out.println("j) Finalizar");
        System.out.println("==========================");
    }

    public static char leerOpcion() {

        char opcion = ' ';

        boolean correcta = false;

        while (!correcta) {

            try {

                System.out.print("Selecciona una opcion: ");

                String entrada = teclado.nextLine().trim().toLowerCase();

                if (entrada.length() == 1 &&
                        entrada.charAt(0) >= 'a' &&
                        entrada.charAt(0) <= 'j') {

                    opcion = entrada.charAt(0);
                    correcta = true;

                } else {

                    System.out.println("Introduce una opcion entre a y j.");
                }

            } catch (Exception e) {

                System.out.println("Error al leer la opcion.");
            }
        }

        return opcion;
    }

    public static double leerDouble(String mensaje) {

        double numero = 0;

        boolean correcto = false;

        while (!correcto) {

            try {

                System.out.print(mensaje);

                String entrada = teclado.nextLine().trim().replace(',', '.');

                numero = Double.parseDouble(entrada);

                if (Double.isFinite(numero)) {

                    correcto = true;

                } else {

                    System.out.println("Introduce un numero real valido.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Error: debes introducir un numero real.");
            }
        }

        return numero;
    }

    public static boolean leerSiNo(String mensaje) {

        boolean respuesta = false;
        boolean correcta = false;

        while (!correcta) {

            System.out.print(mensaje);

            String entrada = teclado.nextLine().trim().toLowerCase();

            if (entrada.equals("s")) {

                respuesta = true;
                correcta = true;

            } else if (entrada.equals("n")) {

                respuesta = false;
                correcta = true;

            } else {

                System.out.println("Introduce s o n.");
            }
        }

        return respuesta;
    }

    public static boolean comprobarVacio(ArrayList<Double> numeros) {

        if (numeros.isEmpty()) {

            System.out.println("El ArrayList esta vacio.");
            return true;

        } else {

            return false;
        }
    }

    // a) MOSTRAR MAXIMO Y MINIMO
    public static void mostrarMaximoMinimo(ArrayList<Double> numeros) {

        if (!comprobarVacio(numeros)) {

            double maximo = numeros.get(0);
            double minimo = numeros.get(0);

            for (int i = 1; i < numeros.size(); i++) {

                if (numeros.get(i) > maximo) {

                    maximo = numeros.get(i);
                }

                if (numeros.get(i) < minimo) {

                    minimo = numeros.get(i);
                }
            }

            System.out.println("Valor maximo: " + maximo);
            System.out.println("Valor minimo: " + minimo);
        }
    }

    // b) BUSCAR UN NUMERO
    public static void buscarNumero(ArrayList<Double> numeros) {

        if (!comprobarVacio(numeros)) {

            double numero = leerDouble("Introduce el numero que quieres buscar: ");

            if (numeros.contains(numero)) {

                System.out.println("El numero se encuentra en el ArrayList.");

            } else {

                System.out.println("El numero no se encuentra.");
            }
        }
    }

    // c) BUSCAR Y BORRAR UN NUMERO
    public static void buscarYBorrar(ArrayList<Double> numeros) {

        if (!comprobarVacio(numeros)) {

            double numero = leerDouble("Introduce el numero que quieres borrar: ");

            int posicion = numeros.indexOf(numero);

            if (posicion != -1) {

                numeros.remove(posicion);

                System.out.println("Numero borrado correctamente.");

            } else {

                System.out.println("Error: el numero no se encuentra.");
            }
        }
    }

    // d) CONVERTIR ARRAYLIST EN ARRAY
    public static void convertirArray(ArrayList<Double> numeros) {

        if (!comprobarVacio(numeros)) {

            Double[] array = numeros.toArray(new Double[0]);

            System.out.println("Contenido del array:");

            for (int i = 0; i < array.length; i++) {

                System.out.println("Posicion " + i + ": " + array[i]);
            }
        }
    }

    // e) MOSTRAR NUMERO DE ELEMENTOS
    public static void mostrarCantidad(ArrayList<Double> numeros) {

        if (!comprobarVacio(numeros)) {

            System.out.println("Numero de elementos: " + numeros.size());
        }
    }

    // f) INSERTAR ELEMENTO AL FINAL
    public static void insertarFinal(ArrayList<Double> numeros) {

        double numero = leerDouble("Introduce el numero que quieres insertar: ");

        numeros.add(numero);

        System.out.println("Numero insertado al final correctamente.");
    }

    // g) INSERTAR ELEMENTO EN UNA POSICION
    public static void insertarPosicion(ArrayList<Double> numeros) {

        int posicion = leerEntero(
                "Introduce la posicion donde quieres insertar el numero: ",
                0,
                numeros.size()
        );

        double numero = leerDouble("Introduce el numero: ");

        numeros.add(posicion, numero);

        System.out.println("Numero insertado correctamente.");
    }

    // h) BORRAR ELEMENTO DE UNA POSICION
    public static void borrarPosicion(ArrayList<Double> numeros) {

        if (!comprobarVacio(numeros)) {

            int posicion = leerEntero(
                    "Introduce la posicion que quieres borrar: ",
                    0,
                    numeros.size() - 1
            );

            double eliminado = numeros.remove(posicion);

            System.out.println("Numero eliminado: " + eliminado);
        }
    }

    // i) CALCULAR SUMA Y MEDIA
    public static void calcularSumaMedia(ArrayList<Double> numeros) {

        if (!comprobarVacio(numeros)) {

            double suma = 0;

            for (int i = 0; i < numeros.size(); i++) {

                suma = suma + numeros.get(i);
            }

            double media = suma / numeros.size();

            System.out.println("Suma: " + suma);
            System.out.println("Media aritmetica: " + media);
        }
    }

    // METODO PARA LEER ENTEROS CON VALIDACION DE RANGO
    public static int leerEntero(String mensaje, int minimo, int maximo) {

        int numero = 0;

        boolean correcto = false;

        while (!correcto) {

            try {

                System.out.print(mensaje);

                numero = Integer.parseInt(teclado.nextLine().trim());

                if (numero >= minimo && numero <= maximo) {

                    correcto = true;

                } else {

                    System.out.println(
                            "Error: introduce una posicion entre "
                                    + minimo + " y " + maximo
                    );
                }

            } catch (NumberFormatException e) {

                System.out.println("Error: debes introducir un numero entero.");
            }
        }

        return numero;
    }
}
