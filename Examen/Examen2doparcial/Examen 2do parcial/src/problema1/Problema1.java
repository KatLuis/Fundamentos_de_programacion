package problema1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Problema1 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[][] productos = new String[10][4];

        // 1. Lectura de los 10 productos
        for (int i = 0; i < 10; i++) {
            System.out.println("--- Producto " + (i + 1) + " ---");
            System.out.print("Código: ");
            productos[i][0] = br.readLine();

            System.out.print("Nombre: ");
            productos[i][1] = br.readLine();

            System.out.print("Precio: ");
            productos[i][2] = br.readLine();

            System.out.print("Cantidad: ");
            productos[i][3] = br.readLine();
        }

        // 2. Inicialización de variables según el algoritmo
        int stockTotal = 0;
        int productosAgotados = 0;
        int mayorStock = Integer.parseInt(productos[0][3]);
        String codigoMayor = productos[0][0];

        // 3. Procesamiento de datos
        for (int i = 0; i < 10; i++) {
            int cantidad = Integer.parseInt(productos[i][3]);
            stockTotal = stockTotal + cantidad;

            if (cantidad == 0) {
                productosAgotados = productosAgotados + 1;
            }

            if (cantidad > mayorStock) {
                mayorStock = cantidad;
                codigoMayor = productos[i][0];
            }
        }

        // 4. Salida exacta solicitada
        System.out.println("\nStock Total = " + stockTotal);
        System.out.println("Productos Agotados = " + productosAgotados);
        System.out.println("Mayor Stock = " + mayorStock);
        System.out.println("Codigo Mayor Stock = " + codigoMayor);
    }
}