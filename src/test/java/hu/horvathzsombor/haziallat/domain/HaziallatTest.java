package hu.horvathzsombor.haziallat.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HaziallatTest {

    @Test
    void uresNevvelNemLehetLetrehozni() {
        assertThrows(IllegalArgumentException.class, () -> new Kutya("  "));
        assertThrows(IllegalArgumentException.class, () -> new Kutya(null));
    }

    @Test
    void etetesCsokkentiAzEhseget() {
        Haziallat allat = new Kutya("Bodri");
        allat.etet(10, 0);
        assertEquals(10, allat.getEhseg());
        assertEquals(3, allat.getEtelATalban());
    }

    @Test
    void azErtekekNemMennekNullaAla() {
        Haziallat allat = new Kutya("Bodri");
        allat.etet(500, 0);
        assertEquals(0, allat.getEhseg());
    }

    @Test
    void faradtAllatNemJatszik() {
        Haziallat allat = new Kutya("Bodri");
        allat.visszaallit(20, 50, 10, 100, 100, 0, false);
        assertFalse(allat.jatszik());
        assertEquals(50, allat.getKedv());
    }

    @Test
    void alvasLeptetiANapotEsKipihenti() {
        Haziallat allat = new Macska("Cirmi");
        allat.alszik();
        assertEquals(1, allat.getNap());
        assertEquals(Haziallat.MAX, allat.getEnergia());
    }

    @Test
    void alvasGyogyitHaNemEhes() {
        Haziallat allat = new Kutya("Bodri");
        allat.visszaallit(20, 80, 80, 100, 50, 0, false);
        allat.alszik();
        assertEquals(60, allat.getEgeszseg());
    }

    @Test
    void alvasNemGyogyitHaEhes() {
        Haziallat allat = new Kutya("Bodri");
        allat.visszaallit(70, 80, 80, 100, 50, 0, false);
        allat.alszik();
        assertEquals(50, allat.getEgeszseg());
    }

    @Test
    void elhanyagoltAllatEgeszsegeRomlik() {
        Haziallat allat = new Kutya("Bodri");
        allat.visszaallit(90, 80, 80, 100, 100, 0, true);
        allat.elteltIdo();
        assertEquals(82, allat.getEgeszseg());
    }

    @Test
    void nullaEgeszseggelNemEl() {
        Haziallat allat = new Kutya("Bodri");
        allat.visszaallit(20, 80, 80, 100, 0, 0, false);
        assertFalse(allat.el());
    }

    @Test
    void gyogyitasMegszuntetiABetegseget() {
        Haziallat allat = new Kutya("Bodri");
        allat.megbetegszik();
        allat.gyogyit();
        assertFalse(allat.isBeteg());
    }

    @Test
    void ervenytelenVisszaallitasKivetelt() {
        Haziallat allat = new Kutya("Bodri");
        assertThrows(IllegalArgumentException.class, () -> allat.visszaallit(150, 80, 80, 100, 100, 0, false));
        assertThrows(IllegalArgumentException.class, () -> allat.visszaallit(20, 80, 80, 100, 100, -1, false));
    }

    @Test
    void hangulatBetegsegnel() {
        Haziallat allat = new Kutya("Bodri");
        assertEquals(Haziallat.Hangulat.BOLDOG, allat.hangulat());
        allat.megbetegszik();
        assertEquals(Haziallat.Hangulat.BETEG, allat.hangulat());
    }

    @Test
    void aTalEvesKozbenKiurul() {
        Haziallat allat = new Kutya("Bodri");
        allat.etet(0, 0);
        allat.eszikATalbol();
        assertEquals(2, allat.getEtelATalban());
        allat.uritiATalat();
        assertEquals(0, allat.getEtelATalban());
        assertTrue(allat.rajz(0).contains("___"));
    }
}
