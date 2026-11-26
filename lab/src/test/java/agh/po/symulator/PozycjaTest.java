package agh.po.symulator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PozycjaTest {

    @Test
    void testPrzemiescDodatnie() {
        // Trójkąt 3-4-5: odległość od (0,0) do (3,4) to 5.0
        Pozycja p = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(3.0, 4.0);

        p.przemiesc(1.0, 2.5, cel); // krok = 2.5 (dokładnie połowa drogi)

        assertEquals(1.5, p.getX(), 0.001);
        assertEquals(2.0, p.getY(), 0.001);
    }

    @Test
    void testPrzemiescUjemne() {
        Pozycja p = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(-3.0, -4.0);

        p.przemiesc(1.0, 2.5, cel);

        assertEquals(-1.5, p.getX(), 0.001);
        assertEquals(-2.0, p.getY(), 0.001);
    }

    @Test
    void testNiePrzeskakujeCelu() {
        Pozycja p = new Pozycja(0.0, 0.0);
        Pozycja cel = new Pozycja(3.0, 4.0);

        p.przemiesc(1.0, 100.0, cel); // krok większy niż odległość 5.0

        assertEquals(3.0, p.getX(), 0.001);
        assertEquals(4.0, p.getY(), 0.001);
    }

    @Test
    void testZeroUjemneINull() {
        Pozycja p = new Pozycja(2.0, 3.0);
        Pozycja cel = new Pozycja(10.0, 10.0);

        // 1. Przypadek null
        p.przemiesc(1.0, 5.0, null);
        assertEquals(2.0, p.getX(), 0.001);
        assertEquals(3.0, p.getY(), 0.001);

        // 2. Przypadek 0 (czas = 0 lub prędkość = 0)
        p.przemiesc(0.0, 5.0, cel);
        p.przemiesc(1.0, 0.0, cel);
        assertEquals(2.0, p.getX(), 0.001);
        assertEquals(3.0, p.getY(), 0.001);

        // 3. Przypadek ujemnego dt / prędkości
        p.przemiesc(-1.0, 5.0, cel);
        p.przemiesc(1.0, -5.0, cel);
        assertEquals(2.0, p.getX(), 0.001);
        assertEquals(3.0, p.getY(), 0.001);
    }
}