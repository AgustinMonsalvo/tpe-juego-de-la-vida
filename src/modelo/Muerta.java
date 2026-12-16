package modelo;

public class Muerta extends Estado {

    protected FabricaEstados fabrica;

    public Muerta(FabricaEstados fabrica) {
        this.fabrica = fabrica;
    }

    public boolean estaViva() {
        return false;
    }

    public Estado calcularProximo(int vecinosVivos) {
        if (vecinosVivos == 3) {
            return fabrica.crearViva();
        }
        return this;
    }

    public char simbolo() {
        return '.';
    }
}
