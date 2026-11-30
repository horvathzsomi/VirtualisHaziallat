package hu.horvathzsombor.haziallat.persistence;

import hu.horvathzsombor.haziallat.domain.AllatTipus;
import hu.horvathzsombor.haziallat.domain.Eredmeny;
import hu.horvathzsombor.haziallat.domain.Gazdi;
import hu.horvathzsombor.haziallat.domain.Haziallat;
import hu.horvathzsombor.haziallat.domain.Sarkany;
import hu.horvathzsombor.haziallat.domain.Toplista;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TarolokTest {

    @TempDir
    Path mappa;

    @Test
    void mentesUtanUgyanaztToltiVissza() throws IOException {
        JatekTarolo tarolo = new JatekTarolo(mappa.resolve("mentes.txt"));
        Haziallat allat = new Sarkany("Smaug");
        allat.visszaallit(40, 60, 70, 50, 90, 7, true);
        Gazdi gazdi = new Gazdi(55);
        gazdi.hozzaad(Gazdi.TAP, 2);
        gazdi.hozzaad(Gazdi.GYOGYSZER, 1);

        tarolo.ment(allat, gazdi);
        MentettJatek betoltott = tarolo.betolt();

        Haziallat a = betoltott.getAllat();
        assertInstanceOf(Sarkany.class, a);
        assertEquals("Smaug", a.getNev());
        assertEquals(40, a.getEhseg());
        assertEquals(7, a.getNap());
        assertTrue(a.isBeteg());
        assertEquals(55, betoltott.getGazdi().getPenz());
        assertEquals(2, betoltott.getGazdi().mennyi(Gazdi.TAP));
        assertEquals(1, betoltott.getGazdi().mennyi(Gazdi.GYOGYSZER));
    }

    @Test
    void serultMentesreIOException() throws IOException {
        Path fajl = mappa.resolve("mentes.txt");
        Files.writeString(fajl, "KUTYA;Bodri;abc\n", StandardCharsets.UTF_8);
        assertThrows(IOException.class, () -> new JatekTarolo(fajl).betolt());
    }

    @Test
    void torlesUtanNincsMentes() throws IOException {
        JatekTarolo tarolo = new JatekTarolo(mappa.resolve("mentes.txt"));
        tarolo.ment(new Sarkany("Smaug"), new Gazdi(0));
        assertTrue(tarolo.vanMentes());
        tarolo.torol();
        assertFalse(tarolo.vanMentes());
    }

    @Test
    void toplistaMentesEsBetoltes() throws IOException {
        ToplistaTarolo tarolo = new ToplistaTarolo(mappa.resolve("toplista.txt"));
        Toplista toplista = new Toplista();
        toplista.hozzaad(new Eredmeny("Bodri", AllatTipus.KUTYA, 5, false));
        toplista.hozzaad(new Eredmeny("Cirmi", AllatTipus.MACSKA, 20, true));

        tarolo.ment(toplista);
        Toplista betoltott = tarolo.betolt();

        assertEquals(2, betoltott.osszes().size());
        assertEquals("Cirmi", betoltott.osszes().get(0).getNev());
        assertTrue(betoltott.osszes().get(0).isGyozelem());
    }

    @Test
    void hianyzoToplistaUres() throws IOException {
        Toplista toplista = new ToplistaTarolo(mappa.resolve("nincs.txt")).betolt();
        assertEquals(0, toplista.osszes().size());
    }
}
