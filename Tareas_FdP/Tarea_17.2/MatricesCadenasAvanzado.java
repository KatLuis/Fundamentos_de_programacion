import java.util.Random;
import java.util.Scanner;

/*
 * Programa: MatricesCadenasAvanzado.java
 * Actividad: Tarea 17 - TAREAMATRICES_06 (27 operaciones sobre matrices de texto 20x20)
 * Alumna: Hernandez Luis Karen - Matricula: 2253320602
 * Grupo: 1 K - Ciclo: 2026-3
 */
public class MatricesCadenasAvanzado {

    static final int TAM = 20;
    static final Scanner entrada = new Scanner(System.in);
    static final Random azar = new Random();

    public static void main(String[] args) {
        String[][] matM = new String[TAM][TAM];
        String[][] matN = new String[TAM][TAM];
        String[][] matT = new String[TAM][TAM];
        limpiarTabla(matM);
        limpiarTabla(matN);

        int sel;
        do {
            desplegarMenu();
            sel = pedirEntero("Seleccione opcion: ");
            switch (sel) {
                case 1: capturaManual(matM); break;
                case 2: cargaAleatoria(matM); break;
                case 3: cargaAleatoria(matN); break;
                case 4: imprimirTabla(matM, "M"); break;
                case 5: imprimirTabla(matN, "N"); break;
                case 6: localizarExacta(matM); break;
                case 7: mostrarOcurrencias(matM); break;
                case 8: sustituirTexto(matM); break;
                case 9: extremosLongitud(matM); break;
                case 10: contarCeldas(matM); break;
                case 11: calcularTranspuesta(matM, matT); break;
                case 12: unirTodaMatriz(matM); break;
                case 13: detectarPalindromos(matM); break;
                case 14: ordenarPorFilas(matM); break;
                case 15: ordenarGlobal(matM); break;
                case 16: analizarVocalesConsonantes(matM); break;
                case 17: convertirMayusculas(matM); break;
                case 18: convertirMinusculas(matM); break;
                case 19: invertirCadenas(matM); break;
                case 20: filtrarLongitudMinima(matM); break;
                case 21: buscarConComodines(matM); break;
                case 22: buscarConRegex(matM); break;
                case 23: listarPalabrasUnicas(matM); break;
                case 24: graficoFrecuenciaPalabras(matM); break;
                case 25: graficoFrecuenciaLetras(matM); break;
                case 26: compararTablas(matM, matN); break;
                case 27: visualizarDiferencias(matM, matN); break;
                case 0: System.out.println("Cerrando aplicacion..."); break;
                default: System.out.println("Opcion invalida. Intente nuevamente.");
            }
        } while (sel != 0);
    }

    static void desplegarMenu() {
        System.out.println("\n===== GESTOR AVANZADO DE MATRICES DE CADENAS =====");
        System.out.println("--- OPERACIONES BASICAS ---");
        System.out.println("1. Llenar M manualmente          2. Llenar M aleatoriamente");
        System.out.println("3. Llenar N aleatoriamente       4. Mostrar matriz M");
        System.out.println("5. Mostrar matriz N              6. Buscar palabra exacta");
        System.out.println("7. Contar apariciones            8. Reemplazar palabra");
        System.out.println("9. Palabra mas larga / corta     10. Contar vacias / ocupadas");
        System.out.println("11. Transpuesta de M             12. Concatenar toda M");
        System.out.println("13. Buscar palindromos           14. Ordenar filas de M");
        System.out.println("15. Ordenar toda M               16. Vocales y consonantes");
        System.out.println("17. Pasar a MAYUSCULAS           18. Pasar a minusculas");
        System.out.println("19. Invertir palabras            20. Filtrar por longitud");
        System.out.println("--- OPERACIONES AVANZADAS ---");
        System.out.println("21. Busqueda con comodines (* y ?)");
        System.out.println("22. Busqueda con regex simplificado");
        System.out.println("23. Contar palabras distintas en M");
        System.out.println("24. Histograma de frecuencias de palabras");
        System.out.println("25. Frecuencia de letras en M");
        System.out.println("26. Comparar matrices M y N");
        System.out.println("27. Mapa visual de diferencias M vs N");
        System.out.println("0. Salir");
    }

    static int pedirEntero(String etiqueta) {
        while (true) {
            System.out.print(etiqueta);
            String txt = entrada.nextLine().trim();
            try {
                return Integer.parseInt(txt);
            } catch (NumberFormatException ex) {
                System.out.println("Error: ingrese un numero entero valido.");
            }
        }
    }

    static String pedirCadena(String etiqueta) {
        System.out.print(etiqueta);
        return entrada.nextLine().trim();
    }

    static void limpiarTabla(String[][] m) {
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                m[f][c] = "";
    }

    static void capturaManual(String[][] m) {
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                m[f][c] = pedirCadena("Celda [" + (f + 1) + "," + (c + 1) + "]: ");
    }

    static void cargaAleatoria(String[][] m) {
        String[] banco = { "sol", "luna", "mar", "cielo", "arbol", "reconocer", "oso", "radar",
                           "computadora", "libro", "nube", "fuego", "anilina", "programa", "a" };
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                m[f][c] = banco[azar.nextInt(banco.length)];
        System.out.println("Matriz cargada con palabras aleatorias.");
    }

    static void imprimirTabla(String[][] m, String id) {
        System.out.println("\n===== MATRIZ " + id + " =====");
        for (int f = 0; f < TAM; f++) {
            StringBuilder linea = new StringBuilder();
            for (int c = 0; c < TAM; c++)
                linea.append(String.format("%-12s", m[f][c]));
            System.out.println(linea);
        }
    }

    static void localizarExacta(String[][] m) {
        String obj = pedirCadena("Palabra a buscar: ");
        boolean existe = false;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                if (m[f][c].equals(obj)) {
                    System.out.println("Localizada en [" + (f + 1) + "," + (c + 1) + "]");
                    existe = true;
                }
        if (!existe) System.out.println("No se encontraron coincidencias.");
    }

    static int contarOcurrencias(String[][] m, String obj) {
        int total = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                if (m[f][c].equals(obj)) total++;
        return total;
    }

    static void mostrarOcurrencias(String[][] m) {
        String obj = pedirCadena("Palabra a contar: ");
        System.out.println("Apariciones: " + contarOcurrencias(m, obj));
    }

    static void sustituirTexto(String[][] m) {
        String ant = pedirCadena("Palabra actual: ");
        String nue = pedirCadena("Palabra nueva: ");
        int cambios = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                if (m[f][c].equals(ant)) {
                    m[f][c] = nue;
                    cambios++;
                }
        System.out.println("Celdas actualizadas: " + cambios);
    }

    static void extremosLongitud(String[][] m) {
        int maxL = 0, minL = Integer.MAX_VALUE;
        String larga = "", corta = "";
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                if (!m[f][c].isEmpty()) {
                    int tam = m[f][c].length();
                    if (tam > maxL) { maxL = tam; larga = m[f][c]; }
                    if (tam < minL) { minL = tam; corta = m[f][c]; }
                }
        if (maxL == 0) {
            System.out.println("La matriz no tiene palabras.");
            return;
        }
        System.out.println("Mas larga: " + larga + " (" + maxL + " caracteres)");
        System.out.println("Mas corta: " + corta + " (" + minL + " caracteres)");
    }

    static void contarCeldas(String[][] m) {
        int vacias = 0, llenas = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++) {
                if (m[f][c].isEmpty()) vacias++;
                else llenas++;
            }
        System.out.println("Vacias: " + vacias + " | Con texto: " + llenas);
    }

    static void calcularTranspuesta(String[][] m, String[][] t) {
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                t[f][c] = m[c][f];
        imprimirTabla(t, "M^T (TRANSPUESTA)");
    }

    static void unirTodaMatriz(String[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                if (!m[f][c].isEmpty()) sb.append(m[f][c]).append(" ");
        System.out.println(sb);
        System.out.println("Longitud total: " + sb.length());
    }

    static boolean esPalindromo(String pal) {
        int n = pal.length();
        if (n < 2) return false;
        for (int i = 0; i < n / 2; i++)
            if (pal.charAt(i) != pal.charAt(n - 1 - i)) return false;
        return true;
    }

    static void detectarPalindromos(String[][] m) {
        int hallados = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                if (!m[f][c].isEmpty() && esPalindromo(m[f][c])) {
                    System.out.println(" [" + (f + 1) + "," + (c + 1) + "] = " + m[f][c]);
                    hallados++;
                }
        System.out.println("Total palindromos: " + hallados);
    }

    static void ordenarPorFilas(String[][] m) {
        for (int f = 0; f < TAM; f++)
            for (int i = 0; i < TAM - 1; i++)
                for (int j = 0; j < TAM - 1 - i; j++)
                    if (m[f][j].compareTo(m[f][j + 1]) > 0) {
                        String aux = m[f][j];
                        m[f][j] = m[f][j + 1];
                        m[f][j + 1] = aux;
                    }
        imprimirTabla(m, "M ORDENADA POR FILAS");
    }

    static void ordenarGlobal(String[][] m) {
        String[] vec = new String[TAM * TAM];
        int k = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++) vec[k++] = m[f][c];

        for (int i = 0; i < vec.length - 1; i++)
            for (int j = 0; j < vec.length - 1 - i; j++)
                if (vec[j].compareTo(vec[j + 1]) > 0) {
                    String aux = vec[j];
                    vec[j] = vec[j + 1];
                    vec[j + 1] = aux;
                }

        k = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++) m[f][c] = vec[k++];
        imprimirTabla(m, "M ORDENADA GLOBALMENTE");
    }

    static boolean esVocal(char ch) {
        return "aeiouAEIOU".indexOf(ch) >= 0;
    }

    static boolean esLetra(char ch) {
        return (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
    }

    static void analizarVocalesConsonantes(String[][] m) {
        int voc = 0, cons = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                for (int i = 0; i < m[f][c].length(); i++) {
                    char ch = m[f][c].charAt(i);
                    if (esVocal(ch)) voc++;
                    else if (esLetra(ch)) cons++;
                }
        System.out.println("Vocales: " + voc + " | Consonantes: " + cons);
    }

    static void convertirMayusculas(String[][] m) {
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++) m[f][c] = m[f][c].toUpperCase();
        imprimirTabla(m, "M MAYUSCULAS");
    }

    static void convertirMinusculas(String[][] m) {
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++) m[f][c] = m[f][c].toLowerCase();
        imprimirTabla(m, "M MINUSCULAS");
    }

    static String invertirTexto(String txt) {
        StringBuilder sb = new StringBuilder();
        for (int i = txt.length() - 1; i >= 0; i--) sb.append(txt.charAt(i));
        return sb.toString();
    }

    static void invertirCadenas(String[][] m) {
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++) m[f][c] = invertirTexto(m[f][c]);
        imprimirTabla(m, "M INVERTIDA");
    }

    static void filtrarLongitudMinima(String[][] m) {
        int min = pedirEntero("Longitud minima: ");
        int borradas = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                if (!m[f][c].isEmpty() && m[f][c].length() < min) {
                    m[f][c] = "";
                    borradas++;
                }
        System.out.println("Palabras eliminadas: " + borradas);
        imprimirTabla(m, "M FILTRADA");
    }

    static boolean evaluarComodin(String texto, String patron) {
        int lt = texto.length(), lp = patron.length();
        boolean[][] dp = new boolean[lt + 1][lp + 1];
        dp[0][0] = true;
        for (int j = 1; j <= lp; j++)
            dp[0][j] = patron.charAt(j - 1) == '*' && dp[0][j - 1];
        for (int i = 1; i <= lt; i++) {
            for (int j = 1; j <= lp; j++) {
                char cp = patron.charAt(j - 1);
                char ct = texto.charAt(i - 1);
                if (cp == '*') dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                else if (cp == '?' || cp == ct) dp[i][j] = dp[i - 1][j - 1];
            }
        }
        return dp[lt][lp];
    }

    static void buscarConComodines(String[][] m) {
        String pat = pedirCadena("Patron con comodines (* y ?): ");
        int total = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                if (!m[f][c].isEmpty() && evaluarComodin(m[f][c].toLowerCase(), pat.toLowerCase())) {
                    System.out.println(" [" + (f + 1) + "," + (c + 1) + "] = " + m[f][c]);
                    total++;
                }
        System.out.println("Coincidencias totales: " + total);
    }

    static boolean esDigito(char c) { return c >= '0' && c <= '9'; }
    static boolean esAlfanum(char c) { return esLetra(c) || esDigito(c); }

    static boolean coincideSimbolo(char car, String tok) {
        if (tok.equals(".")) return true;
        if (tok.length() == 2) {
            char tipo = tok.charAt(1);
            if (tipo == 'd') return esDigito(car);
            if (tipo == 'w') return esAlfanum(car);
            return car == tipo;
        }
        return car == tok.charAt(0);
    }

    static boolean retrocesoRegex(String p, int pi, String t, int ti, boolean finAnclado) {
        if (pi == p.length()) return !finAnclado || ti == t.length();
        String tok;
        int sig;
        if (p.charAt(pi) == '\\' && pi + 1 < p.length()) {
            tok = p.substring(pi, pi + 2);
            sig = pi + 2;
        } else {
            tok = p.substring(pi, pi + 1);
            sig = pi + 1;
        }
        char cuant = sig < p.length() ? p.charAt(sig) : '\0';
        if (cuant == '*' || cuant == '+' || cuant == '?') {
            int min = (cuant == '+') ? 1 : 0;
            int max = (cuant == '?') ? 1 : Integer.MAX_VALUE;
            int n = 0;
            while (n < max && ti + n < t.length() && coincideSimbolo(t.charAt(ti + n), tok)) n++;
            for (int k = n; k >= min; k--)
                if (retrocesoRegex(p, sig + 1, t, ti + k, finAnclado)) return true;
            return false;
        }
        if (ti < t.length() && coincideSimbolo(t.charAt(ti), tok))
            return retrocesoRegex(p, sig, t, ti + 1, finAnclado);
        return false;
    }

    static boolean evaluarRegex(String texto, String patron) {
        boolean iniAnclado = patron.startsWith("^");
        if (iniAnclado) patron = patron.substring(1);
        boolean finAnclado = patron.endsWith("$") && !patron.endsWith("\\$");
        if (finAnclado) patron = patron.substring(0, patron.length() - 1);
        if (iniAnclado) return retrocesoRegex(patron, 0, texto, 0, finAnclado);
        for (int ini = 0; ini <= texto.length(); ini++)
            if (retrocesoRegex(patron, 0, texto, ini, finAnclado)) return true;
        return false;
    }

    static void buscarConRegex(String[][] m) {
        String pat = pedirCadena("Patron regex (^ $ . * + ? \\d \\w): ");
        int total = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                if (!m[f][c].isEmpty() && evaluarRegex(m[f][c], pat)) {
                    System.out.println(" [" + (f + 1) + "," + (c + 1) + "] = " + m[f][c]);
                    total++;
                }
        System.out.println("Coincidencias totales: " + total);
    }

    static int contarFrecuencias(String[][] m, String[] unicas, int[] frec) {
        int dist = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                if (!m[f][c].isEmpty()) {
                    boolean hallada = false;
                    for (int k = 0; k < dist; k++)
                        if (unicas[k].equals(m[f][c])) {
                            frec[k]++;
                            hallada = true;
                        }
                    if (!hallada) {
                        unicas[dist] = m[f][c];
                        frec[dist] = 1;
                        dist++;
                    }
                }
        return dist;
    }

    static void listarPalabrasUnicas(String[][] m) {
        String[] unicas = new String[TAM * TAM];
        int[] frec = new int[TAM * TAM];
        int dist = contarFrecuencias(m, unicas, frec);
        int suma = 0;
        for (int k = 0; k < dist; k++) suma += frec[k];
        System.out.println("Celdas no vacias: " + suma + " | Palabras distintas: " + dist);
        for (int k = 0; k < dist; k++)
            System.out.println(" " + (k + 1) + ". " + unicas[k]);
    }

    static String construirBarra(int largo, char ch) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < largo; i++) sb.append(ch);
        return sb.toString();
    }

    static void graficoFrecuenciaPalabras(String[][] m) {
        String[] unicas = new String[TAM * TAM];
        int[] frec = new int[TAM * TAM];
        int dist = contarFrecuencias(m, unicas, frec);
        for (int i = 0; i < dist - 1; i++)
            for (int j = 0; j < dist - 1 - i; j++)
                if (frec[j] < frec[j + 1]) {
                    String tp = unicas[j]; unicas[j] = unicas[j + 1]; unicas[j + 1] = tp;
                    int tf = frec[j]; frec[j] = frec[j + 1]; frec[j + 1] = tf;
                }
        int maxF = dist > 0 ? frec[0] : 0;
        System.out.println("\n===== HISTOGRAMA DE PALABRAS =====");
        for (int k = 0; k < dist; k++) {
            int ancho = maxF > 0 ? (frec[k] * 40) / maxF : 0;
            System.out.println(unicas[k] + " (" + frec[k] + "): " + construirBarra(ancho, '#'));
        }
    }

    static void graficoFrecuenciaLetras(String[][] m) {
        int[] conteo = new int[26];
        Integer[] idx = new Integer[26];
        for (int k = 0; k < 26; k++) idx[k] = k;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++)
                for (char ch : m[f][c].toLowerCase().toCharArray())
                    if (ch >= 'a' && ch <= 'z') conteo[ch - 'a']++;

        for (int i = 0; i < 25; i++)
            for (int j = 0; j < 25 - i; j++)
                if (conteo[idx[j]] < conteo[idx[j + 1]]) {
                    Integer aux = idx[j]; idx[j] = idx[j + 1]; idx[j + 1] = aux;
                }
        int maxF = conteo[idx[0]];
        System.out.println("\n===== FRECUENCIA DE LETRAS =====");
        for (int k = 0; k < 26; k++) {
            int pos = idx[k];
            if (conteo[pos] > 0) {
                int ancho = maxF > 0 ? (conteo[pos] * 40) / maxF : 0;
                System.out.println((char) ('a' + pos) + " (" + conteo[pos] + "): " + construirBarra(ancho, '*'));
            }
        }
    }

    static void compararTablas(String[][] m, String[][] n) {
        int ig = 0, dif = 0, vacM = 0, vacN = 0;
        for (int f = 0; f < TAM; f++)
            for (int c = 0; c < TAM; c++) {
                if (m[f][c].isEmpty()) vacM++;
                if (n[f][c].isEmpty()) vacN++;
                if (m[f][c].equals(n[f][c])) {
                    if (!m[f][c].isEmpty()) ig++;
                } else {
                    dif++;
                    System.out.println(" Dif [" + (f + 1) + "," + (c + 1) + "]: M='" + m[f][c] + "' vs N='" + n[f][c] + "'");
                }
            }
        System.out.println("Iguales: " + ig + " | Diferentes: " + dif + " | Vacias M: " + vacM + " | Vacias N: " + vacN);
        System.out.println(dif == 0 ? "CONCLUSION: M y N son IDENTICAS." : "CONCLUSION: M y N son DIFERENTES.");
    }

    static void visualizarDiferencias(String[][] m, String[][] n) {
        System.out.println("\n===== MAPA DE DIFERENCIAS (. igual | X diferente) =====");
        for (int f = 0; f < TAM; f++) {
            StringBuilder fila = new StringBuilder();
            for (int c = 0; c < TAM; c++)
                fila.append(m[f][c].equals(n[f][c]) ? ". " : "X ");
            System.out.println(fila);
        }
    }
}