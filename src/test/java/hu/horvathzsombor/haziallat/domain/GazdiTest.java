package hu.horvathzsombor.haziallat.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GazdiTest {

    @Test
    void fizetesLevonjaAPenzt() {
        Gazdi gazdi = new Gazdi(30);
        assertDoesNotThrow(() -> gazdi.fizet(10));
        assertEquals(20, gazdi.getPenz());
    }

    @Test
    void kevesPenzeseteenKivetelEsNemValtozik() {
        Gazdi gazdi = new Gazdi(5);
        NincsElegPenzException e = assertThrows(NincsElegPenzException.class, () -> gazdi.fizet(25));
        assertEquals(20, e.getHiany());
        assertEquals(5, gazdi.getPenz());
    }

    @Test
    void negativPenzzelNemLehetLetrehozni() {
        assertThrows(IllegalArgumentException.class, () -> new Gazdi(-1));
    }

    @Test
    void targyakHozzaadasaEsElhasznalasa() {
        Gazdi gazdi = new Gazdi(0);
        gazdi.hozzaad(Gazdi.TAP, 2);
        assertTrue(gazdi.elhasznal(Gazdi.TAP));
        assertEquals(1, gazdi.mennyi(Gazdi.TAP));
        assertFalse(gazdi.elhasznal(Gazdi.GYOGYSZER));
    }

    @Test
    void aLeltarKivulrolNemModosithato() {
        Gazdi gazdi = new Gazdi(0);
        gazdi.hozzaad(Gazdi.TAP, 1);
        assertThrows(UnsupportedOperationException.class, () -> gazdi.getTargyak().put(Gazdi.TAP, 99));
    }
}
