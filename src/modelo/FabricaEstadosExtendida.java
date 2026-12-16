package modelo;

public class FabricaEstadosExtendida extends FabricaEstados {

    public Estado crearViva() {
        return new VivaEnfermable(this);
    }

    public Estado crearEnferma() {
        return new Enferma(this);
    }

    public Estado crearLatente() {
        return new Latente(this);
    }

    public Estado crearPorSimbolo(char simbolo) {
        if (simbolo == 'E' || simbolo == 'e') {
            return crearEnferma();
        }
        if (simbolo == 'X' || simbolo == 'x' || simbolo == 'L' || simbolo == 'l') {
            return crearLatente();
        }
        return super.crearPorSimbolo(simbolo);
    }

    public Estado crearAleatorio() {
        double r = Math.random();
        if (r < 0.35) {
            return crearViva();
        }
        if (r < 0.70) {
            return crearMuerta();
        }
        if (r < 0.85) {
            return crearEnferma();
        }
        return crearLatente();
    }
}
