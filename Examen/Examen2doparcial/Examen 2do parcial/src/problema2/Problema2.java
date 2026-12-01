package problema2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Problema2 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] opciones = {
            "Productos",
            "Punto de Venta",
            "Inventario",
            "Ventas",
            "Salida"
        };

        int opcionSeleccionada;

        do {
            MostrarMenu(opciones);
            opcionSeleccionada = leerOpcionValida(br, opciones.length);
            ejecutarOpcion(opcionSeleccionada);
            System.out.println();
        } while (opcionSeleccionada != 5);
    }

    // Procedimiento solicitado para mostrar el menú con ciclo
    public static void MostrarMenu(String[] opciones) {
        System.out.println("=======================");
        System.out.println("TIENDA DE ABARROTES LA PEQUEÑA");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
    }

    // Función para leer texto desde consola
    public static String leerEntrada(BufferedReader br) throws IOException {
        System.out.print("Seleccione una opción: ");
        return br.readLine();
    }

    // Función para validar opción vacía y fuera de rango
    public static int leerOpcionValida(BufferedReader br, int totalOpciones) throws IOException {
        int opcion = -1;
        boolean valido = false;

        while (!valido) {
            String entrada = leerEntrada(br);

            if (entrada == null || entrada.trim().isEmpty()) {
                System.out.println("Error: La opción no puede estar vacía.");
            } else {
                try {
                    opcion = Integer.parseInt(entrada.trim());
                    if (opcion < 1 || opcion > totalOpciones) {
                        System.out.println("Error: Opción fuera de rango (1 - " + totalOpciones + ").");
                    } else {
                        valido = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Ingrese un número válido.");
                }
            }
        }
        return opcion;
    }

    // Procedimiento para mostrar el mensaje según la opción elegida
    public static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("Menu Productos");
                break;
            case 2:
                System.out.println("Menu Punto de Venta");
                break;
            case 3:
                System.out.println("Menu Inventario");
                break;
            case 4:
                System.out.println("Menu Ventas");
                break;
            case 5:
                System.out.println("Salida del Sistema");
                break;
        }
    }
}