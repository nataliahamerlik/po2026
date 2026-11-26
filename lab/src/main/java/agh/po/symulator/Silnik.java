package agh.po.symulator;

public class Silnik extends Komponent {
    private int maxObroty;
    private int obroty;

    public Silnik(String producent, String model, String nazwa, double waga, double cena, int maxObroty) {
        super(producent, model, nazwa, waga, cena);
        this.maxObroty = Math.max(0, maxObroty);
        this.obroty = 0;
    }

    public void uruchom() {
        this.obroty = Math.min(800, maxObroty);
    }

    public void zatrzymaj() {
        this.obroty = 0;
    }

    public void zwiekszObroty() {
        this.obroty = Math.min(this.obroty + 500, maxObroty);
    }

    public void zmniejszObroty() {
        this.obroty = Math.max(this.obroty - 500, 0);
    }

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }
}