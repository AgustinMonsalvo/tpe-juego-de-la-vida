package modelo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CargadorTablero {

    public Tablero cargarDesdeArchivo(String ruta, FabricaEstados fabrica) throws IOException {
        if (ruta == null || ruta.trim().isEmpty()) {
            throw new IllegalArgumentException("La ruta del archivo no puede estar vacia.");
        }
        if (fabrica == null) {
            throw new IllegalArgumentException("La fabrica de estados no puede ser nula.");
        }

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String primeraLinea = br.readLine();
            if (primeraLinea == null) {
                throw new IllegalArgumentException("El archivo esta vacio.");
            }

            String[] partes = primeraLinea.trim().split("\\s+");
            if (partes.length != 2) {
                throw new IllegalArgumentException("La primera linea debe indicar filas y columnas.");
            }

            int filas;
            int columnas;
            try {
                filas = Integer.parseInt(partes[0]);
                columnas = Integer.parseInt(partes[1]);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Las dimensiones deben ser numeros enteros.");
            }

            Tablero tablero = new Tablero(filas, columnas, fabrica);

            for (int f = 0; f < filas; f++) {
                String linea = br.readLine();
                if (linea == null) {
                    throw new IllegalArgumentException("El archivo tiene menos filas de las indicadas.");
                }
                linea = linea.trim();
                if (linea.length() != columnas) {
                    throw new IllegalArgumentException("La fila " + (f + 1) + " no tiene " + columnas + " columnas.");
                }
                for (int c = 0; c < columnas; c++) {
                    Estado estado = fabrica.crearPorSimbolo(linea.charAt(c));
                    tablero.setCelda(f, c, new Celda(estado));
                }
            }

            String extra = br.readLine();
            while (extra != null) {
                if (!extra.trim().isEmpty()) {
                    throw new IllegalArgumentException("El archivo tiene mas filas de las indicadas.");
                }
                extra = br.readLine();
            }

            return tablero;
        }
    }

    public Tablero crearAleatorio(int filas, int columnas, FabricaEstados fabrica) {
        Tablero tablero = new Tablero(filas, columnas, fabrica);
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                tablero.setCelda(f, c, new Celda(fabrica.crearAleatorio()));
            }
        }
        return tablero;
    }
}
