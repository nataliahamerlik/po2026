package agh.po.symulator;

public class Main {
    public static void main(String[] args) {
        Sprzeglo sprzeglo = new Sprzeglo("LuK", "RepSet", "Sprzęgło", 12.5, 1500.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", "Skrzynia", 65.0, 6000.0, 6, sprzeglo);
        Silnik silnik = new Silnik("VW", "2.0 TDI", "Silnik", 150.0, 12000.0, 5000);
        Pozycja start = new Pozycja(0.0, 0.0);

        Samochod auto = new Samochod("KR 12345", "Golf", 220.0, silnik, skrzynia, start);

        auto.wlacz();

        // Poprawna zmiana biegu ze sprzęgłem
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();

        silnik.zwiekszObroty();
        auto.jedzDo(new Pozycja(30.0, 40.0));
        auto.wyswietlStan();

        // Próba zmiany biegu bez sprzęgła (złapanie wyjątku)
        try {
            skrzynia.zmniejszBieg();
        } catch (IllegalStateException e) {
            System.out.println("Złapano wyjątek: " + e.getMessage());
        }

        // Poprawna redukcja ze sprzęgłem i wyłączenie
        sprzeglo.wcisnij();
        skrzynia.zmniejszBieg();
        sprzeglo.zwolnij();

        auto.wylacz();
        auto.wyswietlStan();
    }
}