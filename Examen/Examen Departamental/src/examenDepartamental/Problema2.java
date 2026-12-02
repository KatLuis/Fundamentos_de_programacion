package examenDepartamental;

public class Problema2 {
    public static void main(String[] args) {

        // Matriz bidimensional de caracteres de 10 filas x 10 columnas
        char[][] arbol = new char[10][10];

        // ---------- INICIALIZAR LA MATRIZ CON ESPACIOS EN BLANCO ----------
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                arbol[i][j] = ' ';
            }
        }

        // ---------- CONSTRUIR LA COPA (filas 0 a 7) ----------
        // En cada fila, el ancho de la copa crece cada 2 filas.
        // r = cuantas columnas hay a cada lado del centro (entre las columnas 4 y 5).
        for (int i = 0; i <= 7; i++) {
            int r = (i / 2) + 1;
            for (int j = 0; j < 10; j++) {
                // Las posiciones de la copa van de la columna (5 - r) a la (4 + r)
                if (j >= 5 - r && j <= 4 + r) {
                    arbol[i][j] = '*';
                }
            }
        }

        // ---------- CONSTRUIR EL TRONCO (filas 8 y 9) ----------
        for (int i = 8; i <= 9; i++) {
            for (int j = 0; j < 10; j++) {
                // El tronco ocupa las 2 columnas centrales: 4 y 5
                if (j == 4 || j == 5) {
                    arbol[i][j] = '*';
                }
            }
        }

        // ---------- IMPRIMIR LA MATRIZ COMPLETA ----------
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(arbol[i][j]);
            }
            System.out.println(); // salto de linea al terminar cada fila
        }
    }
}