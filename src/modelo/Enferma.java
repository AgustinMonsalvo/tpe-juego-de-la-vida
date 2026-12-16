package modelo;

public class Enferma extends Estado {

    private FabricaEstados fabrica;

    public Enferma(FabricaEstados fabrica) {
        this.fabrica = fabrica;
    }

    public boolean estaViva() {
        return true;
    }

    public Estado calcularProximo(int vecinosVivos) {
        return fabrica.crearMuerta();
    }

    public char simbolo() {
        return 'E';
    }
}
