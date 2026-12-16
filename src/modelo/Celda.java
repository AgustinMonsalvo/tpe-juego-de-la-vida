package modelo;

public class Celda {

    private Estado estado;
    private Estado proximoEstado;

    public Celda(Estado estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo.");
        }
        this.estado = estado;
        this.proximoEstado = estado;
    }

    public boolean estaViva() {
        return estado.estaViva();
    }

    public void calcularProximo(int vecinosVivos) {
        proximoEstado = estado.calcularProximo(vecinosVivos);
    }

    public boolean actualizar() {
        boolean cambio = !estado.equals(proximoEstado);
        estado = proximoEstado;
        return cambio;
    }

    public char simbolo() {
        return estado.simbolo();
    }
}
