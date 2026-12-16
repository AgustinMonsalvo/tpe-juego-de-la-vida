package modelo;

public class FabricaEstados {

    public Estado crearViva() {
        return new Viva(this);
    }

    public Estado crearMuerta() {
        return new Muerta(this);
    }

    public Estado crearPorSimbolo(char simbolo) {
        if (simbolo == 'O' || simbolo == 'o' || simbolo == 'X' || simbolo == 'x') {
            return crearViva();
        }
        if (simbolo == '.') {
            return crearMuerta();
        }
        throw new IllegalArgumentException("Caracter invalido: " + simbolo);
    }

    public Estado crearAleatorio() {
        if (Math.random() < 0.5) {
            return crearViva();
        }
        return crearMuerta();
    }
}
