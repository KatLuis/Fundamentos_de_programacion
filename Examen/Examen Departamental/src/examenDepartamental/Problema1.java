package examenDepartamental;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Problema1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // DIMENSION A[6,6]  -> matriz de 6 filas y 6 columnas
        int[][] A = new int[6][6];

        // ---------- LECTURA DE LA MATRIZ ----------
        // PARA I <- 0 HASTA 5 HACER
        for (int i = 0; i <= 5; i++) {
            // PARA J <- 0 HASTA 5 HACER
            for (int j = 0; j <= 5; j++) {
                // LEER A[I,J]
                System.out.print("A[" + i + "][" + j + "] = ");
                A[i][j] = Integer.parseInt(br.readLine());
            }
        }

        // ---------- INICIALIZACION DE VARIABLES ----------
        int sumaPrincipal = 0;      // SUMAPRINCIPAL <- 0
        int sumaSecundaria = 0;     // SUMASECUNDARIA <- 0
        int mayor = A[0][0];        // MAYOR <- A[0,0]
        int filaMayor = 0;          // FILAMAYOR <- 0
        int columnaMayor = 0;       // COLUMNAMAYOR <- 0

        // ---------- RECORRIDO POR FILAS ----------
        // PARA I <- 0 HASTA 5 HACER
        for (int i = 0; i <= 5; i++) {
            int sumaFila = 0;       // SUMAFILA <- 0 (se reinicia en cada fila)

            // PARA J <- 0 HASTA 5 HACER
            for (int j = 0; j <= 5; j++) {
                // SUMAFILA <- SUMAFILA + A[I,J]
                sumaFila = sumaFila + A[i][j];

                // SI A[I,J] > MAYOR ENTONCES ...
                if (A[i][j] > mayor) {
                    mayor = A[i][j];
                    filaMayor = i;
                    columnaMayor = j;
                }

                // SI I = J ENTONCES (diagonal principal)
                if (i == j) {
                    sumaPrincipal = sumaPrincipal + A[i][j];
                }

                // SI (I + J) = 5 ENTONCES (diagonal secundaria)
                if ((i + j) == 5) {
                    sumaSecundaria = sumaSecundaria + A[i][j];
                }
            } // FINPARA de J

            // ESCRIBIR "Suma fila ", I+1, " = ", SUMAFILA
            System.out.println("Suma fila " + (i + 1) + " = " + sumaFila);
        } // FINPARA de I

        // ---------- RECORRIDO POR COLUMNAS ----------
        // PARA J <- 0 HASTA 5 HACER
        for (int j = 0; j <= 5; j++) {
            int sumaColumna = 0;    // SUMACOLUMNA <- 0 (se reinicia en cada columna)

            // PARA I <- 0 HASTA 5 HACER
            for (int i = 0; i <= 5; i++) {
                // SUMACOLUMNA <- SUMACOLUMNA + A[I,J]
                sumaColumna = sumaColumna + A[i][j];
            } // FINPARA de I

            // ESCRIBIR "Suma columna ", J+1, " = ", SUMACOLUMNA
            System.out.println("Suma columna " + (j + 1) + " = " + sumaColumna);
        } // FINPARA de J

        // ---------- RESULTADOS FINALES ----------
        System.out.println("Diagonal principal = " + sumaPrincipal);
        System.out.println("Diagonal secundaria = " + sumaSecundaria);
        System.out.println("Mayor = " + mayor);
        System.out.println("Posicion = (" + filaMayor + "," + columnaMayor + ")");

        br.close();
    }
}