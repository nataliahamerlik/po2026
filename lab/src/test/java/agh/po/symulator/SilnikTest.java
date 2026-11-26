package agh.po.symulator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SilnikTest {

    @Test
    void testUruchomIZatrzymaj() {
        Silnik silnik = new Silnik("VW", "2.0 TDI", "Silnik", 150.0, 12000.0, 5000);

        assertEquals(0, silnik.getObroty());

        silnik.uruchom();
        assertEquals(800, silnik.getObroty());

        silnik.zatrzymaj();
        assertEquals(0, silnik.getObroty());
    }

    @Test
    void testKontrolaZakresuObrotow() {
        Silnik silnik = new Silnik("VW", "2.0 TDI", "Silnik", 150.0, 12000.0, 1000);

        // Próba zejścia poniżej 0
        silnik.zmniejszObroty();
        assertEquals(0, silnik.getObroty());

        // Próba przekroczenia maxObroty (1000)
        silnik.zwiekszObroty(); // 500
        silnik.zwiekszObroty(); // 1000
        silnik.zwiekszObroty(); // nadal 1000
        assertEquals(1000, silnik.getObroty());

        // Zmniejszenie z 1000 na 500
        silnik.zmniejszObroty();
        assertEquals(500, silnik.getObroty());
    }
}