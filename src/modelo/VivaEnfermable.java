package modelo;

public class VivaEnfermable extends Viva {

    private FabricaEstadosExtendida fabricaExtendida;
    private double probabilidadEnfermarse;

    public VivaEnfermable(FabricaEstadosExtendida fabrica) {
        super(fabrica);
        this.fabricaExtendida = fabrica;
        this.probabilidadEnfermarse = 0.25;
    }

    public VivaEnfermable(FabricaEstadosExtendida fabrica, double probabilidadEnfermarse) {
        super(fabrica);
        if (probabilidadEnfermarse < 0 || probabilidadEnfermarse > 1) {
            throw new IllegalArgumentException("La probabilidad debe estar entre 0 y 1.");
        }
        this.fabricaExtendida = fabrica;
        this.probabilidadEnfermarse = probabilidadEnfermarse;
    }

    public Estado calcularProximo(int vecinosVivos) {
        if (Math.random() < probabilidadEnfermarse) {
            return fabricaExtendida.crearEnferma();
        }
        return super.calcularProximo(vecinosVivos);
    }
}
