package Juego;

public class Ficha {
    private String letra;
    private int puntaje;


    public Ficha(String letra, int puntaje) {
        this.letra = letra;
        this.puntaje = puntaje;
    }

    public int getPuntaje() {
        return puntaje;
    }
}
