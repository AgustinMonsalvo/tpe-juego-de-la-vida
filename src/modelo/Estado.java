package modelo;

public abstract class Estado {

    public abstract boolean estaViva();

    public abstract Estado calcularProximo(int vecinosVivos);

    public abstract char simbolo();

    public boolean equals(Object otro) {
        if (this == otro) {
            return true;
        }
        if (otro == null) {
            return false;
        }
        return this.getClass() == otro.getClass();
    }
}
