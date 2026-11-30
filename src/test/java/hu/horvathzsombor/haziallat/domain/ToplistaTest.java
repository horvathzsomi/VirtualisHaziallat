package hu.horvathzsombor.haziallat.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ToplistaTest {

    @Test
    void tobbNapElorebbKerul() {
        Toplista toplista = new Toplista();
        toplista.hozzaad(new Eredmeny("Bodri", AllatTipus.KUTYA, 5, false));
        toplista.hozzaad(new Eredmeny("Cirmi", AllatTipus.MACSKA, 20, true));
        toplista.hozzaad(new Eredmeny("Smaug", AllatTipus.SARKANY, 12, false));

        List<Eredmeny> lista = toplista.osszes();
        assertEquals("Cirmi", lista.get(0).getNev());
        assertEquals("Smaug", lista.get(1).getNev());
        assertEquals("Bodri", lista.get(2).getNev());
    }

    @Test
    void egyenlosegnelNevSzerint() {
        Toplista toplista = new Toplista();
        toplista.hozzaad(new Eredmeny("Zorro", AllatTipus.KUTYA, 7, false));
        toplista.hozzaad(new Eredmeny("Anna", AllatTipus.MACSKA, 7, false));
        assertEquals("Anna", toplista.osszes().get(0).getNev());
    }

    @Test
    void legjobbakLegfeljebbAnnyitAdAhanyVan() {
        Toplista toplista = new Toplista();
        toplista.hozzaad(new Eredmeny("Bodri", AllatTipus.KUTYA, 5, false));
        assertEquals(1, toplista.legjobbak(5).size());
        assertEquals(0, new Toplista().legjobbak(5).size());
    }
}
