import java.util.Random;
import java.util.Scanner;

/*
 * Programa: GestionMatrizCadenas.java
 * Actividad: Tarea Matrices 05 (Matriz de cadenas 20x20)
 * Alumna: Hernandez Luis Karen - Matricula: 2253320602
 * Grupo: 1 K - Ciclo: 2026-3
 */
public class GestionMatrizCadenas {

    static final int DIM = 20;
    static final int ESPACIO = 12;
    static final Scanner lector = new Scanner(System.in);
    static final Random aleatorio = new Random();

    public static void main(String[] args) {
        String[][] tabla = new String[DIM][DIM];
        String[][] transpuesta = new String[DIM][DIM];
        int op;

        limpiarMatriz(tabla);

        do {
            desplegarMenu();
            op = solicitarEntero("Seleccione una opcion: ");

            switch (op) {
                case 1: capturarManual(tabla); break;
                case 2: generarAleatorio(tabla); break;
                case 3: imprimirMatriz(tabla, "ORIGINAL"); break;
                case 4: localizarPalabra(tabla); break;
                case 5: contarRepeticiones(tabla); break;
                case 6: sustituirPalabra(tabla); break;
                case 7: extremosLongitud(tabla); break;
                case 8: contarVacias(tabla); break;
                case 9: obtenerTranspuesta(tabla, transpuesta); break;
                case 10: unirTodoTexto(tabla); break;
                case 11: listarPalindromos(tabla); break;
                case 12: ordenarPorFilas(tabla); break;
                case 13: ordenarMatrizCompleta(tabla); break;
                case 14: analizarLetras(tabla); break;
                case 15: pasarAMayusculas(tabla); break;
                case 16: pasarAMinusculas(tabla); break;
                case 17: invertirCadaPalabra(tabla); break;
                case 18: filtrarLongitudMinima(tabla); break;
                case 0: System.out.println("Finalizando programa..."); break;
                default: System.out.println("Opcion no reconocida. Intente de nuevo.");
            }
        } while (op != 0);

        lector.close();
    }

    static void desplegarMenu() {
        System.out.println("\n--- MENU DE MATRIZ DE CADENAS (20x20) ---");
        System.out.println("1. Llenar matriz de forma manual");
        System.out.println("2. Llenar matriz con palabras aleatorias");
        System.out.println("3. Mostrar contenido de la matriz");
        System.out.println("4. Buscar posicion de una palabra");
        System.out.println("5. Contar apariciones de una palabra");
        System.out.println("6. Reemplazar una palabra por otra");
        System.out.println("7. Obtener palabra mas larga y mas corta");
        System.out.println("8. Contar celdas vacias y ocupadas");
        System.out.println("9. Calcular matriz transpuesta");
        System.out.println("10. Concatenar todas las palabras en un texto");
        System.out.println("11. Buscar palabras palindromos");
        System.out.println("12. Ordenar cada fila alfabeticamente");
        System.out.println("13. Ordenar toda la matriz alfabeticamente");
        System.out.println("14. Contar total de vocales y consonantes");
        System.out.println("15. Convertir textos a MAYUSCULAS");
        System.out.println("16. Convertir textos a minusculas");
        System.out.println("17. Invertir caracteres de cada palabra");
        System.out.println("18. Filtrar palabras por longitud minima");
        System.out.println("0. Salir");
    }

    static int solicitarEntero(String etiqueta) {
        System.out.print(etiqueta);
        while (!lector.hasNextInt()) {
            lector.next();
            System.out.print("Entrada invalida. Escriba un numero entero: ");
        }
        int num = lector.nextInt();
        lector.nextLine();
        return num;
    }

    static String solicitarTexto(String etiqueta) {
        System.out.print(etiqueta);
        return lector.nextLine();
    }

    static void limpiarMatriz(String[][] m) {
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                m[f][c] = "";
            }
        }
    }

    static void capturarManual(String[][] m) {
        System.out.println("Capture los textos (presione Enter para dejar vacio):");
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                m[f][c] = solicitarTexto("Celda [" + (f + 1) + "," + (c + 1) + "]: ");
            }
        }
        System.out.println("Captura manual completada.");
    }

    static void generarAleatorio(String[][] m) {
        String[] catalogo = {
            "sol", "luna", "mar", "cielo", "arbol", "reconocer", "oso",
            "radar", "computadora", "libro", "nube", "fuego", "anilina",
            "programa", "a"
        };
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                m[f][c] = catalogo[aleatorio.nextInt(catalogo.length)];
            }
        }
        System.out.println("Matriz generada con datos aleatorios.");
    }

    static void imprimirMatriz(String[][] m, String titulo) {
        System.out.println("\n--- MATRIZ " + titulo + " ---");
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                System.out.print(String.format("%-" + ESPACIO + "s", m[f][c]));
            }
            System.out.println();
        }
    }

    static void localizarPalabra(String[][] m) {
        String objetivo = solicitarTexto("Palabra a localizar: ");
        boolean hallada = false;
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                if (m[f][c].equals(objetivo)) {
                    System.out.println("Localizada en fila " + (f + 1) + ", columna " + (c + 1));
                    hallada = true;
                }
            }
        }
        if (!hallada) {
            System.out.println("No se encontro la palabra en la matriz.");
        }
    }

    static void contarRepeticiones(String[][] m) {
        String objetivo = solicitarTexto("Palabra a contar: ");
        int total = 0;
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                if (m[f][c].equals(objetivo)) {
                    total++;
                }
            }
        }
        System.out.println("La palabra '" + objetivo + "' aparece " + total + " veces.");
    }

    static void sustituirPalabra(String[][] m) {
        String original = solicitarTexto("Palabra que desea cambiar: ");
        String reemplazo = solicitarTexto("Palabra nueva: ");
        int cambios = 0;
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                if (m[f][c].equals(original)) {
                    m[f][c] = reemplazo;
                    cambios++;
                }
            }
        }
        System.out.println("Total de celdas modificadas: " + cambios);
    }

    static void extremosLongitud(String[][] m) {
        int maxLen = 0, minLen = Integer.MAX_VALUE;
        String textoLargo = "", textoCorto = "";
        int fMax = 0, cMax = 0, fMin = 0, cMin = 0;

        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                if (!m[f][c].isEmpty()) {
                    int tam = m[f][c].length();
                    if (tam > maxLen) {
                        maxLen = tam; textoLargo = m[f][c];
                        fMax = f + 1; cMax = c + 1;
                    }
                    if (tam < minLen) {
                        minLen = tam; textoCorto = m[f][c];
                        fMin = f + 1; cMin = c + 1;
                    }
                }
            }
        }
        if (maxLen == 0) {
            System.out.println("Aviso: la matriz no tiene palabras almacenadas.");
            return;
        }
        System.out.println("Mas larga: " + textoLargo + " (" + maxLen + " letras) en [" + fMax + "," + cMax + "]");
        System.out.println("Mas corta: " + textoCorto + " (" + minLen + " letras) en [" + fMin + "," + cMin + "]");
    }

    static void contarVacias(String[][] m) {
        int vacias = 0, ocupadas = 0;
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                if (m[f][c].isEmpty()) vacias++;
                else ocupadas++;
            }
        }
        System.out.println("Celdas vacias: " + vacias + " | Celdas con texto: " + ocupadas);
    }

    static void obtenerTranspuesta(String[][] m, String[][] t) {
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                t[f][c] = m[c][f];
            }
        }
        System.out.println("Matriz transpuesta calculada.");
        imprimirMatriz(t, "TRANSPUESTA");
    }

    static void unirTodoTexto(String[][] m) {
        StringBuilder union = new StringBuilder();
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                if (!m[f][c].isEmpty()) {
                    union.append(m[f][c]).append(" ");
                }
            }
        }
        System.out.println("Texto unido:\n" + union);
        System.out.println("Caracteres totales: " + union.length());
    }

    static boolean verificarPalindromo(String palabra) {
        int n = palabra.length();
        if (n < 2) return false;
        for (int i = 0; i < n / 2; i++) {
            if (palabra.charAt(i) != palabra.charAt(n - 1 - i)) return false;
        }
        return true;
    }

    static void listarPalindromos(String[][] m) {
        int encontrados = 0;
        System.out.println("Listado de palindromos:");
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                if (!m[f][c].isEmpty() && verificarPalindromo(m[f][c])) {
                    System.out.println("[" + (f + 1) + "," + (c + 1) + "] -> " + m[f][c]);
                    encontrados++;
                }
            }
        }
        System.out.println("Total de palindromos: " + encontrados);
    }

    static void ordenarPorFilas(String[][] m) {
        for (int f = 0; f < DIM; f++) {
            for (int i = 0; i < DIM - 1; i++) {
                for (int j = 0; j < DIM - 1 - i; j++) {
                    if (m[f][j].compareTo(m[f][j + 1]) > 0) {
                        String aux = m[f][j];
                        m[f][j] = m[f][j + 1];
                        m[f][j + 1] = aux;
                    }
                }
            }
        }
        System.out.println("Filas ordenadas alfabeticamente.");
        imprimirMatriz(m, "ORDENADA POR FILAS");
    }

    static void ordenarMatrizCompleta(String[][] m) {
        String[] arreglo = new String[DIM * DIM];
        int k = 0;
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) arreglo[k++] = m[f][c];
        }
        for (int i = 0; i < arreglo.length - 1; i++) {
            for (int j = 0; j < arreglo.length - 1 - i; j++) {
                if (arreglo[j].compareTo(arreglo[j + 1]) > 0) {
                    String aux = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = aux;
                }
            }
        }
        k = 0;
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) m[f][c] = arreglo[k++];
        }
        System.out.println("Toda la matriz ha sido ordenada alfabeticamente.");
        imprimirMatriz(m, "ORDENADA GLOBAL");
    }

    static void analizarLetras(String[][] m) {
        int voc = 0, cons = 0;
        String listaVocales = "aeiouAEIOU";
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                for (int i = 0; i < m[f][c].length(); i++) {
                    char ch = m[f][c].charAt(i);
                    if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                        if (listaVocales.indexOf(ch) >= 0) voc++;
                        else cons++;
                    }
                }
            }
        }
        System.out.println("Total de vocales: " + voc);
        System.out.println("Total de consonantes: " + cons);
    }

    static void pasarAMayusculas(String[][] m) {
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) m[f][c] = m[f][c].toUpperCase();
        }
        System.out.println("Textos convertidos a MAYUSCULAS.");
        imprimirMatriz(m, "MAYUSCULAS");
    }

    static void pasarAMinusculas(String[][] m) {
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) m[f][c] = m[f][c].toLowerCase();
        }
        System.out.println("Textos convertidos a minusculas.");
        imprimirMatriz(m, "MINUSCULAS");
    }

    static String invertirTexto(String cad) {
        String res = "";
        for (int i = cad.length() - 1; i >= 0; i--) res += cad.charAt(i);
        return res;
    }

    static void invertirCadaPalabra(String[][] m) {
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) m[f][c] = invertirTexto(m[f][c]);
        }
        System.out.println("Todas las palabras fueron invertidas.");
        imprimirMatriz(m, "PALABRAS INVERTIDAS");
    }

    static void filtrarLongitudMinima(String[][] m) {
        int minimo = solicitarEntero("Longitud minima permitida: ");
        int borradas = 0;
        for (int f = 0; f < DIM; f++) {
            for (int c = 0; c < DIM; c++) {
                if (!m[f][c].isEmpty() && m[f][c].length() < minimo) {
                    m[f][c] = "";
                    borradas++;
                }
            }
        }
        System.out.println("Palabras eliminadas por ser cortas: " + borradas);
        imprimirMatriz(m, "FILTRADA");
    }
}