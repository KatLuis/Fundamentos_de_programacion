import java.util.Random;
import java.util.Scanner;

/*
 * Programa: ConsolaJuegosMatrices.java
 * Actividad: Tarea 17 - TAREAMATRICES_07 (6 juegos interactivos basados en matrices)
 * Alumna: Hernandez Luis Karen - Matricula: 2253320602
 * Grupo: 1 K - Ciclo: 2026-3
 */
public class ConsolaJuegosMatrices {

    static final Scanner entrada = new Scanner(System.in);
    static final Random azar = new Random();

    public static void main(String[] args) {
        int op;
        do {
            menuJuegos();
            op = pedirEntero("Elija un juego: ");
            switch (op) {
                case 1: jugarTresEnRaya(); break;
                case 2: jugarBuscaminas(); break;
                case 3: jugarSerpiente(); break;
                case 4: jugarDamas(); break;
                case 5: jugarMemoria(); break;
                case 6: jugarLaberinto(); break;
                case 0: System.out.println("Saliendo de los juegos..."); break;
                default: System.out.println("Opcion no valida.");
            }
        } while (op != 0);
    }

    static void menuJuegos() {
        System.out.println("\n========================================");
        System.out.println("     SALA DE JUEGOS CON MATRICES");
        System.out.println("========================================");
        System.out.println("1. Tres en Raya (3x3)");
        System.out.println("2. Buscaminas (8x8)");
        System.out.println("3. Serpiente (10x10)");
        System.out.println("4. Damas (6x6)");
        System.out.println("5. Memoria (5x5)");
        System.out.println("6. Laberinto (10x10)");
        System.out.println("0. Salir");
    }

    static int pedirEntero(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(entrada.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    static String pedirCadena(String msg) {
        System.out.print(msg);
        return entrada.nextLine().trim();
    }

    static boolean dentroDeLimites(int val, int inf, int sup) {
        return val >= inf && val <= sup;
    }

    static void rellenarTablero(String[][] t, String simbolo) {
        for (int f = 0; f < t.length; f++)
            for (int c = 0; c < t[f].length; c++) t[f][c] = simbolo;
    }

    // --- JUEGO 1: TRES EN RAYA ---
    static void mostrarTresEnRaya(String[][] t) {
        System.out.println("\n   1   2   3");
        for (int f = 0; f < 3; f++) {
            System.out.print((f + 1) + "  ");
            for (int c = 0; c < 3; c++) {
                System.out.print(t[f][c]);
                if (c < 2) System.out.print(" | ");
            }
            System.out.println();
            if (f < 2) System.out.println("  ---+---+---");
        }
    }

    static boolean verificarLinea(String[][] t, String ficha) {
        for (int i = 0; i < 3; i++) {
            if (t[i][0].equals(ficha) && t[i][1].equals(ficha) && t[i][2].equals(ficha)) return true;
            if (t[0][i].equals(ficha) && t[1][i].equals(ficha) && t[2][i].equals(ficha)) return true;
        }
        if (t[0][0].equals(ficha) && t[1][1].equals(ficha) && t[2][2].equals(ficha)) return true;
        return t[0][2].equals(ficha) && t[1][1].equals(ficha) && t[2][0].equals(ficha);
    }

    static void jugarTresEnRaya() {
        String[][] t = new String[3][3];
        rellenarTablero(t, " ");
        int jugador = 1, vencedor = 0, turnos = 0;
        while (vencedor == 0 && turnos < 9) {
            mostrarTresEnRaya(t);
            String ficha = (jugador == 1) ? "X" : "O";
            System.out.println("Turno de " + ficha);
            int f = pedirEntero("Fila (1-3): ");
            int c = pedirEntero("Columna (1-3): ");
            if (dentroDeLimites(f, 1, 3) && dentroDeLimites(c, 1, 3) && t[f - 1][c - 1].equals(" ")) {
                t[f - 1][c - 1] = ficha;
                turnos++;
                if (verificarLinea(t, ficha)) vencedor = jugador;
                else jugador = (jugador == 1) ? 2 : 1;
            } else {
                System.out.println("Casilla ocupada o fuera de rango.");
            }
        }
        mostrarTresEnRaya(t);
        if (vencedor == 1) System.out.println("VICTORIA PARA X!");
        else if (vencedor == 2) System.out.println("VICTORIA PARA O!");
        else System.out.println("EMPATE!");
    }

    // --- JUEGO 2: BUSCAMINAS 8x8 ---
    static int minasAlrededor(int[][] t, int f, int c) {
        int n = 0;
        for (int i = f - 1; i <= f + 1; i++)
            for (int j = c - 1; j <= c + 1; j++)
                if (dentroDeLimites(i, 0, 7) && dentroDeLimites(j, 0, 7) && t[i][j] == -1) n++;
        return n;
    }

    static void mostrarBuscaminas(int[][] t, int[][] vis, int abiertas) {
        System.out.print("\n   ");
        for (int c = 1; c <= 8; c++) System.out.print(c + " ");
        System.out.println();
        for (int f = 0; f < 8; f++) {
            System.out.print((f + 1) + "  ");
            for (int c = 0; c < 8; c++) {
                if (vis[f][c] == 1) {
                    if (t[f][c] == -1) System.out.print("* ");
                    else if (t[f][c] == 0) System.out.print(". ");
                    else System.out.print(t[f][c] + " ");
                } else System.out.print("# ");
            }
            System.out.println();
        }
        System.out.println("Casillas seguras abiertas: " + abiertas + "/54");
    }

    static void jugarBuscaminas() {
        int[][] t = new int[8][8];
        int[][] vis = new int[8][8];
        int colocadas = 0;
        while (colocadas < 10) {
            int f = azar.nextInt(8), c = azar.nextInt(8);
            if (t[f][c] != -1) { t[f][c] = -1; colocadas++; }
        }
        for (int f = 0; f < 8; f++)
            for (int c = 0; c < 8; c++)
                if (t[f][c] != -1) t[f][c] = minasAlrededor(t, f, c);

        boolean aSalvo = true;
        int abiertas = 0;
        while (aSalvo && abiertas < 54) {
            mostrarBuscaminas(t, vis, abiertas);
            int f = pedirEntero("Fila (1-8): ") - 1;
            int c = pedirEntero("Columna (1-8): ") - 1;
            if (dentroDeLimites(f, 0, 7) && dentroDeLimites(c, 0, 7) && vis[f][c] == 0) {
                vis[f][c] = 1;
                if (t[f][c] == -1) {
                    System.out.println("EXPLOSION! Activaste una mina.");
                    aSalvo = false;
                } else {
                    abiertas++;
                    if (t[f][c] == 0) {
                        for (int i = f - 1; i <= f + 1; i++)
                            for (int j = c - 1; j <= c + 1; j++)
                                if (dentroDeLimites(i, 0, 7) && dentroDeLimites(j, 0, 7)
                                        && vis[i][j] == 0 && t[i][j] != -1) {
                                    vis[i][j] = 1;
                                    abiertas++;
                                }
                    }
                }
            } else System.out.println("Coordenada invalida o ya descubierta.");
        }
        if (aSalvo) System.out.println("FELICIDADES! Despejaste el campo minado.");
    }

    // --- JUEGO 3: SERPIENTE 10x10 ---
    static boolean estaEnCuerpo(int[][] seg, int tam, int f, int c) {
        for (int i = 0; i < tam; i++)
            if (seg[i][0] == f && seg[i][1] == c) return true;
        return false;
    }

    static void jugarSerpiente() {
        String[][] t = new String[10][10];
        int[][] seg = new int[100][2];
        int tam = 3;
        seg[0][0] = 5; seg[0][1] = 5;
        seg[1][0] = 5; seg[1][1] = 4;
        seg[2][0] = 5; seg[2][1] = 3;

        int fFruta, cFruta;
        do {
            fFruta = azar.nextInt(10);
            cFruta = azar.nextInt(10);
        } while (estaEnCuerpo(seg, tam, fFruta, cFruta));

        int dir = 4;
        boolean jugando = true;
        while (jugando) {
            rellenarTablero(t, ".");
            t[fFruta][cFruta] = "@";
            for (int i = 0; i < tam; i++) t[seg[i][0]][seg[i][1]] = (i == 0) ? "O" : "o";
            for (int f = 0; f < 10; f++) {
                for (int c = 0; c < 10; c++) System.out.print(t[f][c] + " ");
                System.out.println();
            }
            System.out.println("Longitud: " + tam + " | W/A/S/D mover | Q salir");
            String cmd = pedirCadena("Direccion: ").toLowerCase();
            if (cmd.equals("q")) break;
            if (cmd.equals("w")) dir = 1;
            else if (cmd.equals("s")) dir = 2;
            else if (cmd.equals("a")) dir = 3;
            else if (cmd.equals("d")) dir = 4;

            int nf = seg[0][0], nc = seg[0][1];
            if (dir == 1) nf--; else if (dir == 2) nf++;
            else if (dir == 3) nc--; else if (dir == 4) nc++;

            if (!dentroDeLimites(nf, 0, 9) || !dentroDeLimites(nc, 0, 9) || estaEnCuerpo(seg, tam, nf, nc)) {
                System.out.println("Colision detectada. Fin de la partida.");
                jugando = false;
            } else {
                boolean comio = (nf == fFruta && nc == cFruta);
                if (comio) tam++;
                for (int i = tam - 1; i >= 1; i--) {
                    seg[i][0] = seg[i - 1][0];
                    seg[i][1] = seg[i - 1][1];
                }
                seg[0][0] = nf; seg[0][1] = nc;
                if (comio) {
                    if (tam == 100) { System.out.println("GANASTE! Tablero completo."); break; }
                    do {
                        fFruta = azar.nextInt(10);
                        cFruta = azar.nextInt(10);
                    } while (estaEnCuerpo(seg, tam, fFruta, cFruta));
                }
            }
        }
    }

    // --- JUEGO 4: DAMAS 6x6 ---
    static int totalFichas(String[][] t, String fch) {
        int cnt = 0;
        for (int f = 0; f < 6; f++)
            for (int c = 0; c < 6; c++) if (t[f][c].equals(fch)) cnt++;
        return cnt;
    }

    static void mostrarDamas(String[][] t) {
        System.out.print("\n   ");
        for (int c = 1; c <= 6; c++) System.out.print(c + " ");
        System.out.println();
        for (int f = 0; f < 6; f++) {
            System.out.print((f + 1) + "  ");
            for (int c = 0; c < 6; c++) System.out.print(t[f][c] + " ");
            System.out.println();
        }
    }

    static boolean validarTurnoJugador(String[][] t, int fi, int ci, int ff, int cf) {
        if (!(dentroDeLimites(fi, 0, 5) && dentroDeLimites(ci, 0, 5)
              && dentroDeLimites(ff, 0, 5) && dentroDeLimites(cf, 0, 5))) return false;
        if (!t[fi][ci].equals("X") || !t[ff][cf].equals(".")) return false;
        if (ff == fi - 1 && (cf == ci - 1 || cf == ci + 1)) return true;
        if (ff == fi - 2 && (cf == ci - 2 || cf == ci + 2)) {
            int mf = (fi + ff) / 2, mc = (ci + cf) / 2;
            if (t[mf][mc].equals("O")) { t[mf][mc] = "."; return true; }
        }
        return false;
    }

    static boolean turnoMaquina(String[][] t) {
        int[] dir = { 1, -1 };
        for (int f = 0; f < 6; f++)
            for (int c = 0; c < 6; c++)
                if (t[f][c].equals("O"))
                    for (int d : dir) {
                        int c2 = c + 2 * d, c1 = c + d;
                        if (f + 2 <= 5 && dentroDeLimites(c2, 0, 5)
                                && t[f + 1][c1].equals("X") && t[f + 2][c2].equals(".")) {
                            t[f + 2][c2] = "O"; t[f + 1][c1] = "."; t[f][c] = ".";
                            return true;
                        }
                    }
        for (int f = 0; f < 6; f++)
            for (int c = 0; c < 6; c++)
                if (t[f][c].equals("O"))
                    for (int d : dir) {
                        int c1 = c + d;
                        if (f + 1 <= 5 && dentroDeLimites(c1, 0, 5) && t[f + 1][c1].equals(".")) {
                            t[f + 1][c1] = "O"; t[f][c] = ".";
                            return true;
                        }
                    }
        return false;
    }

    static void jugarDamas() {
        String[][] t = new String[6][6];
        rellenarTablero(t, ".");
        for (int f = 4; f <= 5; f++)
            for (int c = 0; c < 6; c++) if ((f + c) % 2 == 0) t[f][c] = "X";
        for (int f = 0; f <= 1; f++)
            for (int c = 0; c < 6; c++) if ((f + c) % 2 == 0) t[f][c] = "O";

        int turno = 1, ganador = 0;
        while (ganador == 0) {
            mostrarDamas(t);
            if (totalFichas(t, "X") == 0) { ganador = 2; break; }
            if (totalFichas(t, "O") == 0) { ganador = 1; break; }
            if (turno == 1) {
                int fi = pedirEntero("Fila origen (1-6): ") - 1;
                int ci = pedirEntero("Col origen (1-6): ") - 1;
                int ff = pedirEntero("Fila destino (1-6): ") - 1;
                int cf = pedirEntero("Col destino (1-6): ") - 1;
                if (validarTurnoJugador(t, fi, ci, ff, cf)) {
                    t[ff][cf] = "X"; t[fi][ci] = "."; turno = 2;
                } else System.out.println("Jugada no permitida.");
            } else {
                if (turnoMaquina(t)) turno = 1;
                else ganador = 1;
            }
        }
        System.out.println(ganador == 1 ? "GANASTE LA PARTIDA (X)!" : "Gano la CPU (O).");
    }

    // --- JUEGO 5: MEMORIA 5x5 ---
    static void jugarMemoria() {
        String[][] oculto = new String[5][5];
        String[][] visible = new String[5][5];
        rellenarTablero(oculto, ".");
        rellenarTablero(visible, ".");
        int puestas = 0;
        while (puestas < 5) {
            int f = azar.nextInt(5), c = azar.nextInt(5);
            if (oculto[f][c].equals(".")) {
                oculto[f][c] = "ABCDE".substring(puestas, puestas + 1);
                puestas++;
            }
        }
        System.out.println("\nMemorice las letras A, B, C, D, E:");
        for (int f = 0; f < 5; f++) {
            for (int c = 0; c < 5; c++) System.out.print(oculto[f][c] + " ");
            System.out.println();
        }
        pedirCadena("Presione ENTER para ocultar...");
        for (int i = 0; i < 30; i++) System.out.println();

        int aciertos = 0, intentos = 0;
        while (aciertos < 5 && intentos < 10) {
            System.out.println("Intento " + (intentos + 1) + "/10 | Aciertos: " + aciertos + "/5");
            for (int f = 0; f < 5; f++) {
                for (int c = 0; c < 5; c++) System.out.print(visible[f][c] + " ");
                System.out.println();
            }
            String letra = pedirCadena("Letra (A-E): ").toUpperCase();
            int f = pedirEntero("Fila (1-5): ") - 1;
            int c = pedirEntero("Columna (1-5): ") - 1;
            if (dentroDeLimites(f, 0, 4) && dentroDeLimites(c, 0, 4) && visible[f][c].equals(".")) {
                intentos++;
                if (oculto[f][c].equals(letra)) {
                    System.out.println("ACIERTO!");
                    visible[f][c] = letra;
                    aciertos++;
                } else System.out.println("Incorrecto.");
            } else System.out.println("Posicion invalida o repetida.");
        }
        System.out.println(aciertos == 5 ? "COMPLETADO!" : "Fin de intentos. Aciertos: " + aciertos);
    }

    // --- JUEGO 6: LABERINTO 10x10 ---
    static void jugarLaberinto() {
        int[][] mapa = new int[10][10];
        for (int j = 0; j < 8; j++) mapa[2][j] = 1;
        for (int j = 2; j < 10; j++) mapa[5][j] = 1;
        for (int i = 0; i < 6; i++) mapa[i][7] = 1;
        for (int i = 3; i < 10; i++) mapa[i][2] = 1;
        mapa[0][0] = 0; mapa[9][9] = 0;

        int f = 0, c = 0, pasos = 0;
        while (true) {
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    if (i == f && j == c) System.out.print("@ ");
                    else if (i == 9 && j == 9) System.out.print("S ");
                    else if (mapa[i][j] == 1) System.out.print("# ");
                    else System.out.print(". ");
                }
                System.out.println();
            }
            System.out.println("Pasos: " + pasos + " | W/A/S/D mover | Q salir");
            String mov = pedirCadena("Mover: ").toLowerCase();
            if (mov.equals("q")) break;
            int nf = f, nc = c;
            if (mov.equals("w")) nf--; else if (mov.equals("s")) nf++;
            else if (mov.equals("a")) nc--; else if (mov.equals("d")) nc++;

            if ((nf != f || nc != c) && dentroDeLimites(nf, 0, 9) && dentroDeLimites(nc, 0, 9) && mapa[nf][nc] != 1) {
                f = nf; c = nc; pasos++;
                if (f == 9 && c == 9) {
                    System.out.println("META ALCANZADA en " + pasos + " pasos!");
                    break;
                }
            } else System.out.println("Camino bloqueado.");
        }
    }
}