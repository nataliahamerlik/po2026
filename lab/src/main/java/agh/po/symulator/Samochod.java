package agh.po.symulator;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Samochod extends Thread {
    private static final double A = 0.02;

    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;
    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja aktualnaPozycja;

    private volatile Pozycja cel;
    private final List<SamochodListener> listeners = new CopyOnWriteArrayList<>();

    public Samochod(String nrRejest, String model, double predkoscMax,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja aktualnaPozycja) {
        this.stanWlaczenia = false;
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;

        setDaemon(true); // wątek tła: zamyka się razem z aplikacją
        start();         //uruchomienie wątku samochodu
    }

    //Zarządzanie obserwatorami

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    //Wątek ruchu samochodu

    public void jedzDo(Pozycja nowyCel) {
        this.cel = nowyCel;
    }

    @Override
    public void run() {
        double dt = 0.1; // 100 ms = 0.1 s
        while (true) {
            Pozycja docelowa = cel;
            if (docelowa != null && !aktualnaPozycja.rowna(docelowa)) {
                double predkosc = getAktPredkosc();
                if (predkosc > 0) {
                    aktualnaPozycja.przemiesc(dt, predkosc, docelowa);
                    notifyListeners();
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                return;
            }
        }
    }

    // Akcje samochodu

    public void wlacz() {
        this.stanWlaczenia = true;
        silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() {
        this.stanWlaczenia = false;
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
        notifyListeners();
    }

    public void zwiekszBieg() {
        skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void dodajGazu() {
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void ujmijGazu() {
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }

    //Gettery

    public double getWaga() {
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    public double getAktPredkosc() {
        if (!stanWlaczenia || skrzynia.getSprzeglo().isStanSprzegla()) {
            return 0.0;
        }
        double predkosc = A * silnik.getObroty() * skrzynia.getAktPrzelozenie();
        return Math.min(predkosc, predkoscMax);
    }

    public Pozycja getAktPozycja() {
        return aktualnaPozycja;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public String getModel() {
        return model;
    }

    public String getNrRejest() {
        return nrRejest;
    }
    public double getPredkoscMax() {
        return predkoscMax;
    }

    public boolean isStanWlaczenia() {
        return stanWlaczenia;
    }

    public void wyswietlStan() {
        System.out.println("=== " + model + " (" + nrRejest + ") ===");
        System.out.println("Włączony: " + stanWlaczenia);
        System.out.println("Silnik: " + silnik.getNazwa() + " | obroty: " + silnik.getObroty());
        System.out.println("Skrzynia: " + skrzynia.getNazwa() + " | bieg: " + skrzynia.getAktBieg()
                + " | przełożenie: " + skrzynia.getAktPrzelozenie());
        System.out.println("Sprzęgło wciśnięte: " + skrzynia.getSprzeglo().isStanSprzegla());
        System.out.println("Prędkość: " + getAktPredkosc() + " | Waga: " + getWaga());
        System.out.println("Pozycja: " + aktualnaPozycja.getPozycja());
        System.out.println();
    }

    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }
}