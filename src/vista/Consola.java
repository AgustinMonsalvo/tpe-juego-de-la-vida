package vista;

import java.io.IOException;
import java.util.Scanner;
import modelo.CargadorTablero;
import modelo.FabricaEstados;
import modelo.FabricaEstadosExtendida;
import modelo.Tablero;

public class Consola {

    private Scanner scanner;
    private CargadorTablero cargador;

    public Consola() {
        this.scanner = new Scanner(System.in);
        this.cargador = new CargadorTablero();
    }

    public void iniciar() {
        boolean seguir = true;
        while (seguir) {
            System.out.println("=== Juego de la Vida ===");
            FabricaEstados fabrica = elegirModo();
            if (fabrica == null) {
                seguir = false;
            } else {
                Tablero tablero = cargarTablero(fabrica);
                if (tablero != null) {
                    ejecutarSimulacion(tablero);
                }
            }
        }
        System.out.println("Programa finalizado.");
    }

    private FabricaEstados elegirModo() {
        while (true) {
            System.out.println("Seleccione el modo:");
            System.out.println("1 - Clasico (Viva: O, Muerta: .)");
            System.out.println("2 - Extendido (Viva: O, Muerta: ., Enferma: E, Latente: X)");
            System.out.println("0 - Salir");
            int opcion = leerEntero("Opcion: ");

            if (opcion == 1) {
                return new FabricaEstados();
            }
            if (opcion == 2) {
                return new FabricaEstadosExtendida();
            }
            if (opcion == 0) {
                return null;
            }
            System.out.println("Opcion invalida.");
        }
    }

    private Tablero cargarTablero(FabricaEstados fabrica) {
        System.out.println("Como desea inicializar el tablero?");
        System.out.println("1 - Cargar desde archivo");
        System.out.println("2 - Generar aleatorio");
        int opcion = leerEntero("Opcion: ");

        if (opcion == 1) {
            System.out.print("Ruta del archivo (ej: ejemplos/oscilador.txt): ");
            String ruta = scanner.nextLine().trim();
            try {
                return cargador.cargarDesdeArchivo(ruta, fabrica);
            } catch (IOException e) {
                System.out.println("No se pudo abrir el archivo: " + e.getMessage());
                return null;
            } catch (IllegalArgumentException e) {
                System.out.println("Error en el archivo: " + e.getMessage());
                return null;
            }
        }

        if (opcion == 2) {
            int filas = leerEntero("Cantidad de filas: ");
            int columnas = leerEntero("Cantidad de columnas: ");
            try {
                return cargador.crearAleatorio(filas, columnas, fabrica);
            } catch (IllegalArgumentException e) {
                System.out.println("Parametros invalidos: " + e.getMessage());
                return null;
            }
        }

        System.out.println("Opcion invalida.");
        return null;
    }

    private void ejecutarSimulacion(Tablero tablero) {
        System.out.println("Modo de ejecucion:");
        System.out.println("1 - Ejecutar N generaciones");
        System.out.println("2 - Correr indefinidamente");
        int opcion = leerEntero("Opcion: ");

        int intervalo = leerEntero("Intervalo entre generaciones en ms (ej: 500): ");
        if (intervalo < 0) {
            System.out.println("El intervalo no puede ser negativo.");
            return;
        }

        if (opcion == 1) {
            int cantidad = leerEntero("Cantidad de generaciones: ");
            if (cantidad <= 0) {
                System.out.println("La cantidad de generaciones debe ser mayor a cero.");
                return;
            }
            correrGeneraciones(tablero, cantidad, intervalo);
        } else if (opcion == 2) {
            System.out.println("Corriendo indefinidamente (Ctrl+C para detener)...");
            correrIndefinidamente(tablero, intervalo);
        } else {
            System.out.println("Opcion invalida.");
        }
    }

    private void correrGeneraciones(Tablero tablero, int cantidad, int intervalo) {
        mostrarTablero(tablero, 0);
        for (int g = 1; g <= cantidad; g++) {
            esperar(intervalo);
            boolean huboCambios = tablero.avanzarGeneracion();
            mostrarTablero(tablero, g);
            if (!huboCambios) {
                System.out.println("No hubo cambios. Simulacion detenida.");
                return;
            }
        }
    }

    private void correrIndefinidamente(Tablero tablero, int intervalo) {
        int generacion = 0;
        mostrarTablero(tablero, generacion);
        boolean huboCambios = true;
        while (huboCambios) {
            esperar(intervalo);
            generacion++;
            huboCambios = tablero.avanzarGeneracion();
            mostrarTablero(tablero, generacion);
        }
        System.out.println("No hubo cambios. Simulacion detenida.");
    }

    private void mostrarTablero(Tablero tablero, int generacion) {
        System.out.println("Generacion " + generacion + ":");
        for (int f = 0; f < tablero.getFilas(); f++) {
            for (int c = 0; c < tablero.getColumnas(); c++) {
                System.out.print(tablero.getSimbolo(f, c));
            }
            System.out.println();
        }
        System.out.println();
    }

    private void esperar(int milisegundos) {
        if (milisegundos <= 0) {
            return;
        }
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }
}
