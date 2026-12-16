package modelo;

public class Latente extends Estado {

    private FabricaEstados fabrica;

    public Latente(FabricaEstados fabrica) {
        this.fabrica = fabrica;
    }

    public boolean estaViva() {
        return false;
    }

    public Estado calcularProximo(int vecinosVivos) {
        if (vecinosVivos == 1) {
            return fabrica.crearViva();
        }
        return this;
    }

    public char simbolo() {
        return 'X';
    }
}
