import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    // Array de tamaño fijo para validar las asignaturas
    static final String[] ASIGNATURAS_VALIDAS = {"PROG", "LM", "ED", "BD", "I", "IPEI1", "DIGI", "SOS"};

    // Expresiones regulares
    static final String REGEX_NOMBRE = "[A-Za-zÁÉÍÓÚáéíóúÑñ][A-Za-zÁÉÍÓÚáéíóúÑñ0-9 ]{1,29}";
    static final String REGEX_ASIGNATURA = "[A-Z0-9]{1,6}";
    static final String REGEX_NOTA = "10|[0-9]";

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        ArrayList<String> nombres = new ArrayList<>();
        ArrayList<ArrayList<String>> asignaturas = new ArrayList<>();
        ArrayList<ArrayList<Integer>> notas = new ArrayList<>();

        int numAlumnos = pedirNumeroAlumnos(teclado);

        for (int i = 0; i < numAlumnos; i++) {
            nombres.add(pedirNombre(teclado, i + 1));
            asignaturas.add(new ArrayList<>());
            notas.add(new ArrayList<>());
            pedirAsignaturasYNotas(teclado, asignaturas.get(i), notas.get(i));
        }

        mostrarMediaProgramacion(asignaturas, notas);
        mostrarMediaAlumnos(nombres, notas);

        teclado.close();
    }

    // Pide el número de alumnos validando con expresiones regulares (REGEX) y try-catch
    static int pedirNumeroAlumnos(Scanner teclado) {
        while (true) {
            try {
                System.out.print("¿Cuántos alumnos hay en 141GA? ");
                String texto = teclado.nextLine().trim();
                if (!texto.matches("[1-9][0-9]*")) {
                    throw new IllegalArgumentException("Introduce un número entero mayor que 0.");
                }
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Error: el número es demasiado grande.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Pide el nombre de un alumno validando con una expresión regular definida al principio del programa
    static String pedirNombre(Scanner teclado, int numero) {
        while (true) {
            try {
                System.out.print("\nNombre del alumno " + numero + ": ");
                String nombre = teclado.nextLine().trim();
                if (!nombre.matches(REGEX_NOMBRE)) {
                    throw new IllegalArgumentException("Nombre no válido (2-30 caracteres, empieza por una letra).");
                }
                return nombre;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Pide pares asignatura-nota hasta que se escribe FIN (puede ser que algún alumno no curse todas las asignaturas)
    static void pedirAsignaturasYNotas(Scanner teclado, ArrayList<String> asignaturasAlumno,
                                       ArrayList<Integer> notasAlumno) {
        while (true) {
            try {
                System.out.print("Asignatura (o FIN para terminar): ");
                String codigo = teclado.nextLine().trim().toUpperCase();

                if (codigo.equals("FIN")) {
                    break;
                }
                if (!codigo.matches(REGEX_ASIGNATURA)) {
                    throw new IllegalArgumentException("Formato de asignatura no válido.");
                }
                if (!esAsignaturaValida(codigo)) {
                    throw new IllegalArgumentException("La asignatura " + codigo + " no existe.");
                }
                if (asignaturasAlumno.contains(codigo)) {
                    throw new IllegalArgumentException("Ya has introducido la nota de " + codigo + ".");
                }

                System.out.print("Nota de " + codigo + " (0-10): ");
                String textoNota = teclado.nextLine().trim();
                if (!textoNota.matches(REGEX_NOTA)) {
                    throw new IllegalArgumentException("La nota debe ser un entero entre 0 y 10.");
                }

                asignaturasAlumno.add(codigo);
                notasAlumno.add(Integer.parseInt(textoNota));

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Comprueba si lo introducido está en el array de asignaturas válidas
    static boolean esAsignaturaValida(String codigo) {
        for (String valida : ASIGNATURAS_VALIDAS) {
            if (valida.equals(codigo)) {
                return true;
            }
        }
        return false;
    }

    // Nota media de PROG: solo cuentan los alumnos matriculados en ella
    static void mostrarMediaProgramacion(ArrayList<ArrayList<String>> asignaturas,
                                         ArrayList<ArrayList<Integer>> notas) {
        double suma = 0;
        int contador = 0;

        for (int i = 0; i < asignaturas.size(); i++) {
            int posicion = asignaturas.get(i).indexOf("PROG");
            if (posicion != -1) {
                suma += notas.get(i).get(posicion);
                contador++;
            }
        }

        System.out.println("\n===== RESULTADOS =====");
        if (contador == 0) {
            System.out.println("Nadie está matriculado en PROG.");
        } else {
            System.out.printf("Nota media en PROG: %.2f%n", suma / contador);
        }
    }

    // Nota media de cada alumno según las asignaturas en las que está matriculado
    static void mostrarMediaAlumnos(ArrayList<String> nombres, ArrayList<ArrayList<Integer>> notas) {
        for (int i = 0; i < nombres.size(); i++) {
            ArrayList<Integer> notasAlumno = notas.get(i);

            if (notasAlumno.isEmpty()) {
                System.out.println(nombres.get(i) + ": sin asignaturas");
                continue;
            }

            double suma = 0;
            for (int j = 0; j < notasAlumno.size(); j++) {
                suma += notasAlumno.get(j);
            }
            System.out.printf("Nota media de %s: %.2f%n", nombres.get(i), suma / notasAlumno.size());
        }
    }
}