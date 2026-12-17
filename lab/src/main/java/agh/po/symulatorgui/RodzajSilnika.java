package agh.po.symulatorgui;

import agh.po.symulator.Silnik;

public enum RodzajSilnika {
    BENZYNOWY("Toyota", "1.6 VVT-i", "Benzynowy 1.6", 120.0, 6000.0, 6500),
    DIESEL("VW", "2.0 TDI", "Diesel 2.0 TDI", 165.0, 9500.0, 4500),
    SPORTOWY("Audi", "3.0 TFSI", "Benzyna 3.0 V6", 180.0, 22000.0, 7500);

    private final String producent;
    private final String model;
    private final String nazwa;
    private final double waga;
    private final double cena;
    private final int maxObroty;

    RodzajSilnika(String producent, String model, String nazwa, double waga, double cena, int maxObroty) {
        this.producent = producent;
        this.model = model;
        this.nazwa = nazwa;
        this.waga = waga;
        this.cena = cena;
        this.maxObroty = maxObroty;
    }

    public Silnik utworz() {
        return new Silnik(producent, model, nazwa, waga, cena, maxObroty);
    }

    @Override
    public String toString() {
        return nazwa + " (max " + maxObroty + " obr/min)";
    }
}