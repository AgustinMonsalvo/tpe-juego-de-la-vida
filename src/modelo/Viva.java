package modelo;

public class Viva extends Estado {

    protected FabricaEstados fabrica;

    public Viva(FabricaEstados fabrica) {
        this.fabrica = fabrica;
    }

    public boolean estaViva() {
        return true;
    }

    public Estado calcularProximo(int vecinosVivos) {
        if (vecinosVivos == 2 || vecinosVivos == 3) {
            return this;
        }
        return fabrica.crearMuerta();
    }

    public char simbolo() {
        return 'O';
    }
}
