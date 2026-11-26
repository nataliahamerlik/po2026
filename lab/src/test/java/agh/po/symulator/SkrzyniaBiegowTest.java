package agh.po.symulator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SkrzyniaBiegowTest {

    @Test
    void testZmianaBiegowZeSprzeglem() {
        Sprzeglo sprzeglo = new Sprzeglo("LuK", "RepSet", "Sprzęgło", 12.5, 1500.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", "Skrzynia", 65.0, 6000.0, 2, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        assertEquals(1, skrzynia.getAktBieg());

        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg(); // max to 2, nie powinno przekroczyć
        assertEquals(2, skrzynia.getAktBieg());

        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktBieg());
    }

    @Test
    void testWyjatekBezSprzegla() {
        Sprzeglo sprzeglo = new Sprzeglo("LuK", "RepSet", "Sprzęgło", 12.5, 1500.0);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", "6HP", "Skrzynia", 65.0, 6000.0, 6, sprzeglo);

        // Sprzęgło zwolnione -> musi polecieć wyjątek
        assertThrows(IllegalStateException.class, () -> skrzynia.zwiekszBieg());
        assertThrows(IllegalStateException.class, () -> skrzynia.zmniejszBieg());
    }
}
