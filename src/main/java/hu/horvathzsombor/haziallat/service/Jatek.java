package hu.horvathzsombor.haziallat.service;

import hu.horvathzsombor.haziallat.domain.AllatFactory;
import hu.horvathzsombor.haziallat.domain.AllatTipus;
import hu.horvathzsombor.haziallat.domain.Eredmeny;
import hu.horvathzsombor.haziallat.domain.Gazdi;
import hu.horvathzsombor.haziallat.domain.Haziallat;
import hu.horvathzsombor.haziallat.domain.NincsElegPenzException;
import hu.horvathzsombor.haziallat.domain.Toplista;
import hu.horvathzsombor.haziallat.persistence.JatekTarolo;
import hu.horvathzsombor.haziallat.persistence.MentettJatek;
import hu.horvathzsombor.haziallat.persistence.ToplistaTarolo;
import hu.horvathzsombor.haziallat.ui.AllatNezet;
import hu.horvathzsombor.haziallat.ui.Kinezet;
import hu.horvathzsombor.haziallat.ui.Konzol;

import java.io.IOException;
import java.util.List;
import java.util.Random;

public class Jatek {

    private static final int CEL_NAP = 20;
    private static final int KEZDO_PENZ = 30;
    private static final int AR_TAP = 10;
    private static final int AR_FALAT = 8;
    private static final int AR_GYOGYSZER = 25;
    private static final int MUNKA_FIZETES = 15;
    private static final int TOPLISTA_MERET = 5;

    private final Konzol konzol;
    private final AllatNezet nezet;
    private final JatekTarolo tarolo;
    private final ToplistaTarolo toplistaTarolo;
    private final Random rnd = new Random();

    private Haziallat allat;
    private Gazdi gazdi;
    private Toplista toplista;

    public Jatek(Konzol konzol, AllatNezet nezet, JatekTarolo tarolo, ToplistaTarolo toplistaTarolo) {
        this.konzol = konzol;
        this.nezet = nezet;
        this.tarolo = tarolo;
        this.toplistaTarolo = toplistaTarolo;
    }

    public void indit() {
        fejlec();
        toplistaBetoltese();
        if (!kezdes()) {
            return;
        }
        jatekCiklus();
        vege();
    }

    private boolean kezdes() {
        while (true) {
            konzol.kiir("  1  Új játék");
            konzol.kiir("  2  Mentett játék folytatása");
            konzol.kiir("  3  Toplista");
            konzol.kiir("  0  Kilépés");
            int v = konzol.szamotKer(0, 3);
            if (v == 0) {
                return false;
            } else if (v == 1) {
                ujAllat();
                return true;
            } else if (v == 2) {
                if (betoltes()) {
                    return true;
                }
            } else {
                toplistaKiir();
            }
        }
    }

    private void fejlec() {
        konzol.kiir(Kinezet.VONAL);
        konzol.kiir(Kinezet.VASTAG + "            VIRTUÁLIS HÁZIÁLLAT" + Kinezet.ALAP);
        konzol.kiir(Kinezet.CIAN + "    made by Horváth Zsombor (DASSMQ)" + Kinezet.ALAP);
        konzol.kiir(Kinezet.VONAL);
    }

    private void jatekCiklus() {
        boolean fut = true;
        while (fut && allat.el() && allat.getNap() < CEL_NAP) {
            nezet.allapotKiir(allat);
            menuKiir();

            int valasztas = konzol.szamotKer(0, 9);
            boolean telikAzIdo = true;

            switch (valasztas) {
                case 1: etetes(); break;
                case 2: jatszas(); break;
                case 3: alvas(); break;
                case 4: konzol.uzenet(allat.furdet()); break;
                case 5: gyogyitas(); break;
                case 6: konzol.uzenet(allat.trukk()); break;
                case 7: munka(); break;
                case 8: bolt(); telikAzIdo = false; break;
                case 9: mentes(); telikAzIdo = false; break;
                default: kilepes(); fut = false; telikAzIdo = false; break;
            }

            if (telikAzIdo) {
                allat.elteltIdo();
                veletlenEsemeny();
            }
        }
    }

    private void ujAllat() {
        konzol.kiir("Milyen állatot szeretnél?");
        AllatTipus[] tipusok = AllatTipus.values();
        for (int i = 0; i < tipusok.length; i++) {
            konzol.kiir(String.format("  %d  %-9s (%s)", i + 1, tipusok[i].getNev(), tipusok[i].getLeiras()));
        }
        AllatTipus tipus = tipusok[konzol.szamotKer(1, tipusok.length) - 1];

        allat = null;
        while (allat == null) {
            String nev = konzol.szovegetKer("Mi legyen a neve? ");
            try {
                allat = AllatFactory.letrehoz(tipus, nev);
            } catch (IllegalArgumentException e) {
                konzol.hiba(e.getMessage());
            }
        }

        gazdi = new Gazdi(KEZDO_PENZ);
        gazdi.hozzaad(Gazdi.TAP, 3);
        gazdi.hozzaad(Gazdi.FALAT, 1);
        konzol.uzenet(allat.getNev() + " megérkezett! Cél: gondozd " + CEL_NAP + " napig! (Egy alvás = egy nap.)");
    }

    private void menuKiir() {
        konzol.kiir(Kinezet.VEKONY_VONAL);
        konzol.kiir("  Pénz: " + Kinezet.SARGA + gazdi.getPenz() + " Ft" + Kinezet.ALAP);
        konzol.kiir("  1  Etetés     4  Fürdetés    7  Munka");
        konzol.kiir("  2  Játék      5  Gyógyítás   8  Bolt");
        konzol.kiir("  3  Alvás      6  Trükk       9  Mentés");
        konzol.kiir("  0  Kilépés");
        konzol.kiir(Kinezet.VEKONY_VONAL);
    }

    private void etetes() {
        konzol.kiir("Mit adsz enni?");
        konzol.kiir("  1  " + Gazdi.TAP + " (van: " + gazdi.mennyi(Gazdi.TAP) + " db) - jól laktat");
        konzol.kiir("  2  " + Gazdi.FALAT + " (van: " + gazdi.mennyi(Gazdi.FALAT) + " db) - boldoggá tesz");
        int v = konzol.szamotKer(1, 2);

        if (v == 1 && gazdi.elhasznal(Gazdi.TAP)) {
            allat.etet(35, 0);
        } else if (v == 2 && gazdi.elhasznal(Gazdi.FALAT)) {
            allat.etet(10, 15);
        } else {
            konzol.hiba("Ebből már nincs. Vegyél a boltban!");
            return;
        }
        konzol.uzenet("Megtöltötted a tálat. " + allat.getNev() + " nekilát! " + allat.hang());
    }

    private void jatszas() {
        if (!allat.jatszik()) {
            konzol.hiba(allat.getNev() + " túl fáradt a játékhoz. Altasd el!");
            return;
        }
        konzol.kiir("Bújócska! " + allat.getNev() + " elbújt. Hol keresed?");
        konzol.kiir("  1  Az ágy alatt   2  A szekrényben   3  A függöny mögött");
        int tipp = konzol.szamotKer(1, 3);
        int hely = rnd.nextInt(3) + 1;

        if (tipp == hely) {
            allat.kedvNovel(10);
            konzol.uzenet("Megtaláltad! " + allat.getNev() + " nagyon örül. " + allat.hang());
        } else {
            konzol.uzenet("Nincs ott! De így is jól szórakozott.");
        }
    }

    private void alvas() {
        allat.alszik();
        konzol.uzenet(allat.getNev() + " aludt egy nagyot. Új nap: " + allat.getNap() + ". nap");
    }

    private void gyogyitas() {
        if (!allat.isBeteg()) {
            konzol.hiba(allat.getNev() + " nem beteg, nem kell neki gyógyszer.");
        } else if (gazdi.elhasznal(Gazdi.GYOGYSZER)) {
            allat.gyogyit();
            konzol.uzenet(allat.getNev() + " bevette a gyógyszert, és jobban van.");
        } else {
            konzol.hiba("Nincs gyógyszered. A boltban kapsz!");
        }
    }

    private void munka() {
        int a = rnd.nextInt(8) + 2;
        int b = rnd.nextInt(8) + 2;
        konzol.kiir("Dolgozni mentél. A főnököd kérdezi: mennyi " + a + " * " + b + "?");
        int valasz = konzol.szamotKer(0, 100);

        if (valasz == a * b) {
            gazdi.penztKap(MUNKA_FIZETES);
            konzol.uzenet("Helyes! Kaptál " + MUNKA_FIZETES + " Ft-ot.");
        } else {
            konzol.hiba("Hibás, a helyes válasz " + (a * b) + ". Most nem kaptál pénzt.");
        }
    }

    private void bolt() {
        int v = -1;
        while (v != 0) {
            konzol.kiir(Kinezet.VEKONY_VONAL);
            konzol.kiir(Kinezet.VASTAG + "  BOLT" + Kinezet.ALAP + "   (pénzed: "
                    + Kinezet.SARGA + gazdi.getPenz() + " Ft" + Kinezet.ALAP + ")");
            konzol.kiir("  Leltár: " + Gazdi.TAP + ": " + gazdi.mennyi(Gazdi.TAP) + " db, "
                    + Gazdi.FALAT + ": " + gazdi.mennyi(Gazdi.FALAT) + " db, "
                    + Gazdi.GYOGYSZER + ": " + gazdi.mennyi(Gazdi.GYOGYSZER) + " db");
            konzol.kiir("  1  " + Gazdi.TAP + "           " + AR_TAP + " Ft");
            konzol.kiir("  2  " + Gazdi.FALAT + "   " + AR_FALAT + " Ft");
            konzol.kiir("  3  " + Gazdi.GYOGYSZER + "     " + AR_GYOGYSZER + " Ft");
            konzol.kiir("  0  Kilépés a boltból");
            v = konzol.szamotKer(0, 3);

            if (v == 1) {
                vasarlas(Gazdi.TAP, AR_TAP);
            } else if (v == 2) {
                vasarlas(Gazdi.FALAT, AR_FALAT);
            } else if (v == 3) {
                vasarlas(Gazdi.GYOGYSZER, AR_GYOGYSZER);
            }
        }
    }

    private void vasarlas(String targy, int ar) {
        try {
            gazdi.fizet(ar);
            gazdi.hozzaad(targy, 1);
            konzol.uzenet("Megvetted: " + targy);
        } catch (NincsElegPenzException e) {
            konzol.hiba(e.getMessage() + " Menj dolgozni!");
        }
    }

    private void mentes() {
        try {
            tarolo.ment(allat, gazdi);
            konzol.uzenet("A játék elmentve.");
        } catch (IOException e) {
            konzol.hiba("Nem sikerült menteni: " + e.getMessage());
        }
    }

    private boolean betoltes() {
        if (!tarolo.vanMentes()) {
            konzol.hiba("Még nincs mentett játék.");
            return false;
        }
        try {
            MentettJatek mentett = tarolo.betolt();
            allat = mentett.getAllat();
            gazdi = mentett.getGazdi();
            konzol.uzenet("Visszatértél! " + allat.getNev() + " már várt. " + allat.hang());
            return true;
        } catch (IOException e) {
            konzol.hiba(e.getMessage());
            return false;
        }
    }

    private void kilepes() {
        konzol.kiir("Elmented a játékot kilépés előtt?  1  Igen   2  Nem");
        if (konzol.szamotKer(1, 2) == 1) {
            mentes();
        }
    }

    private void veletlenEsemeny() {
        int dobas = rnd.nextInt(100);

        if (allat.getTisztasag() < 30 && dobas < 30 && !allat.isBeteg()) {
            allat.megbetegszik();
            konzol.hiba("Jaj! " + allat.getNev() + " megbetegedett a kosztól. Gyógyszer kell!");
        } else if (dobas < 5) {
            gazdi.penztKap(10);
            konzol.uzenet("Szerencse! Séta közben találtál 10 Ft-ot.");
        }
    }

    private void vege() {
        boolean befejezodott = !allat.el() || allat.getNap() >= CEL_NAP;
        konzol.kiir(Kinezet.VONAL);
        if (!allat.el()) {
            konzol.hiba(allat.getNev() + " nagyon beteg lett, egy állatmenhely vette gondozásba.");
            konzol.hiba("VÉGE A JÁTÉKNAK. " + allat.getNap() + " napig gondoztad.");
        } else if (allat.getNap() >= CEL_NAP) {
            konzol.kiir(Kinezet.ZOLD + Kinezet.VASTAG + "  GRATULÁLOK, NYERTÉL! " + CEL_NAP
                    + " napig gondoztad: " + allat.getNev() + Kinezet.ALAP);
        } else {
            konzol.uzenet("Viszlát! " + allat.getNev() + " várni fog rád.");
        }
        konzol.kiir(Kinezet.VONAL);

        if (befejezodott) {
            mentesTorlese();
            toplista.hozzaad(new Eredmeny(allat.getNev(), allat.getTipus(), allat.getNap(), allat.el()));
            toplistaMentese();
            toplistaKiir();
        }
    }

    private void toplistaBetoltese() {
        try {
            toplista = toplistaTarolo.betolt();
        } catch (IOException e) {
            konzol.hiba(e.getMessage() + " Üres toplistával indulunk.");
            toplista = new Toplista();
        }
    }

    private void toplistaMentese() {
        try {
            toplistaTarolo.ment(toplista);
        } catch (IOException e) {
            konzol.hiba("A toplistát nem sikerült menteni: " + e.getMessage());
        }
    }

    private void toplistaKiir() {
        konzol.kiir(Kinezet.VEKONY_VONAL);
        konzol.kiir(Kinezet.VASTAG + "  TOPLISTA" + Kinezet.ALAP);
        List<Eredmeny> legjobbak = toplista.legjobbak(TOPLISTA_MERET);
        if (legjobbak.isEmpty()) {
            konzol.kiir("  Még nincs befejezett játék.");
        }
        for (int i = 0; i < legjobbak.size(); i++) {
            Eredmeny e = legjobbak.get(i);
            konzol.kiir(String.format("  %d. %-12s %-8s %2d nap  %s", i + 1, e.getNev(),
                    e.getTipus().getNev(), e.getNapok(), e.isGyozelem() ? "győzelem" : "vereség"));
        }
        konzol.kiir(Kinezet.VEKONY_VONAL);
    }

    private void mentesTorlese() {
        try {
            tarolo.torol();
        } catch (IOException e) {
            konzol.hiba("A régi mentést nem sikerült törölni: " + e.getMessage());
        }
    }
}
