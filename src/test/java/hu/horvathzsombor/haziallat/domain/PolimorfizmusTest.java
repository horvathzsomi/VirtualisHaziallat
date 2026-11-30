package hu.horvathzsombor.haziallat.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class PolimorfizmusTest {

    @Test
    void aMacskaJobbanMegsertodikFurdeteskor() {
        Haziallat kutya = new Kutya("Bodri");
        Haziallat macska = new Macska("Cirmi");
        kutya.furdet();
        macska.furdet();
        assertEquals(75, kutya.getKedv());
        assertEquals(60, macska.getKedv());
    }

    @Test
    void aSarkanyGyorsabbanFarad() {
        Haziallat kutya = new Kutya("Bodri");
        Haziallat sarkany = new Sarkany("Smaug");
        kutya.elteltIdo();
        sarkany.elteltIdo();
        assertEquals(77, kutya.getEnergia());
        assertEquals(74, sarkany.getEnergia());
    }

    @Test
    void mindenFajnakMasATrukkje() {
        Haziallat[] allatok = {new Kutya("A"), new Macska("B"), new Sarkany("C")};
        String kutyaTrukk = allatok[0].trukk();
        String macskaTrukk = allatok[1].trukk();
        allatok[2].trukk();
        assertNotEquals(kutyaTrukk, macskaTrukk);
        assertEquals(95, allatok[0].getKedv());
        assertEquals(90, allatok[1].getKedv());
        assertEquals(100, allatok[2].getKedv());
    }

    @Test
    void azAnimacioKetKepeUgyanannyiSoros() {
        Haziallat[] allatok = {new Kutya("A"), new Macska("B"), new Sarkany("C")};
        for (Haziallat allat : allatok) {
            assertEquals(allat.rajz(0).split("\n").length, allat.rajz(1).split("\n").length,
                    allat.getFaj() + " két képe különböző magas");
        }
    }
}
