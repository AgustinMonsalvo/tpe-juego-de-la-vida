package modelo;

public class Tablero {

    private Celda[][] celdas;
    private int filas;
    private int columnas;

    public Tablero(int filas, int columnas, FabricaEstados fabrica) {
        if (filas <= 0 || columnas <= 0) {
            throw new IllegalArgumentException("Las dimensiones deben ser mayores a cero.");
        }
        if (fabrica == null) {
            throw new IllegalArgumentException("La fabrica de estados no puede ser nula.");
        }
        this.filas = filas;
        this.columnas = columnas;
        this.celdas = new Celda[filas][columnas];
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                celdas[f][c] = new Celda(fabrica.crearMuerta());
            }
        }
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public void setCelda(int f, int c, Celda celda) {
        validarPosicion(f, c);
        if (celda == null) {
            throw new IllegalArgumentException("La celda no puede ser nula.");
        }
        celdas[f][c] = celda;
    }

    public char getSimbolo(int f, int c) {
        validarPosicion(f, c);
        return celdas[f][c].simbolo();
    }

    private void validarPosicion(int f, int c) {
        if (f < 0 || f >= filas || c < 0 || c >= columnas) {
            throw new IllegalArgumentException("Posicion fuera del tablero.");
        }
    }

    private boolean estaViva(int f, int c) {
        if (f < 0 || f >= filas || c < 0 || c >= columnas) {
            return false;
        }
        return celdas[f][c].estaViva();
    }

    private int contarVecinosVivos(int f, int c) {
        int vivos = 0;
        if (estaViva(f - 1, c - 1)) vivos++;
        if (estaViva(f - 1, c)) vivos++;
        if (estaViva(f - 1, c + 1)) vivos++;
        if (estaViva(f, c - 1)) vivos++;
        if (estaViva(f, c + 1)) vivos++;
        if (estaViva(f + 1, c - 1)) vivos++;
        if (estaViva(f + 1, c)) vivos++;
        if (estaViva(f + 1, c + 1)) vivos++;
        return vivos;
    }

    private void calcularProximos() {
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                int vecinos = contarVecinosVivos(f, c);
                celdas[f][c].calcularProximo(vecinos);
            }
        }
    }

    private boolean actualizarTodas() {
        boolean huboCambios = false;
        for (int f = 0; f < filas; f++) {
            for (int c = 0; c < columnas; c++) {
                if (celdas[f][c].actualizar()) {
                    huboCambios = true;
                }
            }
        }
        return huboCambios;
    }

    public boolean avanzarGeneracion() {
        calcularProximos();
        return actualizarTodas();
    }
}
