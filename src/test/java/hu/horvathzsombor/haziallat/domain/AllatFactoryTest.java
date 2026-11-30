package hu.horvathzsombor.haziallat.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AllatFactoryTest {

    @Test
    void aMegfeleloOsztalytHozzaLetre() {
        assertInstanceOf(Kutya.class, AllatFactory.letrehoz(AllatTipus.KUTYA, "Bodri"));
        assertInstanceOf(Macska.class, AllatFactory.letrehoz(AllatTipus.MACSKA, "Cirmi"));
        assertInstanceOf(Sarkany.class, AllatFactory.letrehoz(AllatTipus.SARKANY, "Smaug"));
    }

    @Test
    void mindenTipushozTudAllatotKesziteni() {
        for (AllatTipus tipus : AllatTipus.values()) {
            Haziallat allat = AllatFactory.letrehoz(tipus, "Teszt");
            assertEquals(tipus, allat.getTipus());
            assertEquals("Teszt", allat.getNev());
        }
    }

    @Test
    void hianyzoTipusraKivetelt() {
        assertThrows(IllegalArgumentException.class, () -> AllatFactory.letrehoz(null, "Bodri"));
    }
}
