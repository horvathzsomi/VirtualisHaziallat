import java.util.Random;
import java.util.Scanner;

public class Jatek {

    private static final int CEL_NAP = 20;
    private static final int AR_TAP = 10;
    private static final int AR_FALAT = 8;
    private static final int AR_GYOGYSZER = 25;

    private Haziallat allat;
    private Gazdi gazdi;
    private Scanner sc = new Scanner(System.in);
    private Random rnd = new Random();

    public void indit() {
        System.out.println(Kinezet.VONAL);
        System.out.println(Kinezet.VASTAG + "            VIRTUÁLIS HÁZIÁLLAT" + Kinezet.ALAP);
        System.out.println(Kinezet.CIAN + "    made by Horváth Zsombor (DASSMQ)" + Kinezet.ALAP);
        System.out.println(Kinezet.VONAL);
        ujAllat();

        boolean fut = true;
        while (fut && allat.el() && allat.getNap() < CEL_NAP) {
            allat.allapotKiir();
            menuKiir();

            int valasztas = szamotKer(0, 8);
            boolean telikAzIdo = true;

            switch (valasztas) {
                case 1: etetes(); break;
                case 2: jatszas(); break;
                case 3: alvas(); break;
                case 4: uzenet(allat.furdet()); break;
                case 5: gyogyitas(); break;
                case 6: uzenet(allat.trukk()); break;
                case 7: munka(); break;
                case 8: bolt(); telikAzIdo = false; break;
                case 0: fut = false; telikAzIdo = false; break;
            }

            if (telikAzIdo) {
                allat.elteltIdo();
                veletlenEsemeny();
            }
        }
        vege();
    }

    private void ujAllat() {
        System.out.println("Milyen állatot szeretnél?");
        System.out.println("  1  Kutya     (pacsit ad)");
        System.out.println("  2  Macska    (utálja a fürdést)");
        System.out.println("  3  Sárkány   (gyorsan elfárad)");
        int faj = szamotKer(1, 3);

        System.out.print("Mi legyen a neve? ");
        String nev = sorBeolvas();
        if (nev.isEmpty()) {
            nev = "Pötyi";
        }

        if (faj == 1) {
            allat = new Kutya(nev);
        } else if (faj == 2) {
            allat = new Macska(nev);
        } else {
            allat = new Sarkany(nev);
        }

        gazdi = new Gazdi(30);
        gazdi.hozzaad(Gazdi.TAP, 3);
        gazdi.hozzaad(Gazdi.FALAT, 1);

        uzenet(nev + " megérkezett! Cél: gondozd " + CEL_NAP + " napig! (Egy alvás = egy nap.)");
    }

    private void menuKiir() {
        System.out.println(Kinezet.VEKONY_VONAL);
        System.out.println("  Pénz: " + Kinezet.SARGA + gazdi.getPenz() + " Ft" + Kinezet.ALAP);
        System.out.println("  1  Etetés     4  Fürdetés    7  Munka");
        System.out.println("  2  Játék      5  Gyógyítás   8  Bolt");
        System.out.println("  3  Alvás      6  Trükk       0  Kilépés");
        System.out.println(Kinezet.VEKONY_VONAL);
    }

    private void etetes() {
        System.out.println("Mit adsz enni?");
        System.out.println("  1  " + Gazdi.TAP + " (van: " + gazdi.mennyi(Gazdi.TAP) + " db) - jól laktat");
        System.out.println("  2  " + Gazdi.FALAT + " (van: " + gazdi.mennyi(Gazdi.FALAT) + " db) - boldoggá tesz");
        int v = szamotKer(1, 2);

        if (v == 1 && gazdi.elhasznal(Gazdi.TAP)) {
            allat.etet(35, 0);
        } else if (v == 2 && gazdi.elhasznal(Gazdi.FALAT)) {
            allat.etet(10, 15);
        } else {
            hiba("Ebből már nincs. Vegyél a boltban!");
            return;
        }
        uzenet("Megtöltötted a tálat. " + allat.getNev() + " nekilát! " + allat.hang());
    }

    private void jatszas() {
        if (!allat.jatszik()) {
            hiba(allat.getNev() + " túl fáradt a játékhoz. Altasd el!");
            return;
        }
        System.out.println("Bújócska! " + allat.getNev() + " elbújt. Hol keresed?");
        System.out.println("  1  Az ágy alatt   2  A szekrényben   3  A függöny mögött");
        int tipp = szamotKer(1, 3);
        int hely = rnd.nextInt(3) + 1;

        if (tipp == hely) {
            allat.kedvNovel(10);
            uzenet("Megtaláltad! " + allat.getNev() + " nagyon örül. " + allat.hang());
        } else {
            uzenet("Nincs ott! De így is jól szórakozott.");
        }
    }

    private void alvas() {
        allat.alszik();
        uzenet(allat.getNev() + " aludt egy nagyot. Új nap: " + allat.getNap() + ". nap");
    }

    private void gyogyitas() {
        if (!allat.isBeteg()) {
            hiba(allat.getNev() + " nem beteg, nem kell neki gyógyszer.");
        } else if (gazdi.elhasznal(Gazdi.GYOGYSZER)) {
            allat.gyogyit();
            uzenet(allat.getNev() + " bevette a gyógyszert, és jobban van.");
        } else {
            hiba("Nincs gyógyszered. A boltban kapsz!");
        }
    }

    private void munka() {
        int a = rnd.nextInt(8) + 2;
        int b = rnd.nextInt(8) + 2;
        System.out.println("Dolgozni mentél. A főnököd kérdezi: mennyi " + a + " * " + b + "?");
        int valasz = szamotKer(0, 100);

        if (valasz == a * b) {
            gazdi.penztKap(15);
            uzenet("Helyes! Kaptál 15 Ft-ot.");
        } else {
            hiba("Hibás, a helyes válasz " + (a * b) + ". Most nem kaptál pénzt.");
        }
    }

    private void bolt() {
        int v = -1;
        while (v != 0) {
            System.out.println(Kinezet.VEKONY_VONAL);
            System.out.println(Kinezet.VASTAG + "  BOLT" + Kinezet.ALAP + "   (pénzed: "
                    + Kinezet.SARGA + gazdi.getPenz() + " Ft" + Kinezet.ALAP + ")");
            gazdi.leltarKiir();
            System.out.println("  1  " + Gazdi.TAP + "           " + AR_TAP + " Ft");
            System.out.println("  2  " + Gazdi.FALAT + "   " + AR_FALAT + " Ft");
            System.out.println("  3  " + Gazdi.GYOGYSZER + "     " + AR_GYOGYSZER + " Ft");
            System.out.println("  0  Kilépés a boltból");
            v = szamotKer(0, 3);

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
        if (gazdi.fizet(ar)) {
            gazdi.hozzaad(targy, 1);
            uzenet("Megvetted: " + targy);
        } else {
            hiba("Nincs elég pénzed. Menj dolgozni!");
        }
    }

    private void veletlenEsemeny() {
        int dobas = rnd.nextInt(100);

        if (allat.getTisztasag() < 30 && dobas < 30 && !allat.isBeteg()) {
            allat.megbetegszik();
            hiba("Jaj! " + allat.getNev() + " megbetegedett a kosztól. Gyógyszer kell!");
        } else if (dobas < 5) {
            gazdi.penztKap(10);
            uzenet("Szerencse! Séta közben találtál 10 Ft-ot.");
        }
    }

    private void vege() {
        System.out.println(Kinezet.VONAL);
        if (!allat.el()) {
            hiba(allat.getNev() + " nagyon beteg lett, egy állatmenhely vette gondozásba.");
            hiba("VÉGE A JÁTÉKNAK. " + allat.getNap() + " napig gondoztad.");
        } else if (allat.getNap() >= CEL_NAP) {
            System.out.println(Kinezet.ZOLD + Kinezet.VASTAG + "  GRATULÁLOK, NYERTÉL! " + CEL_NAP
                    + " napig gondoztad: " + allat.getNev() + Kinezet.ALAP);
        } else {
            uzenet("Viszlát! " + allat.getNev() + " várni fog rád.");
        }
        System.out.println(Kinezet.VONAL);
    }

    private void uzenet(String szoveg) {
        System.out.println(Kinezet.SARGA + "» " + szoveg + Kinezet.ALAP);
    }

    private void hiba(String szoveg) {
        System.out.println(Kinezet.PIROS + "» " + szoveg + Kinezet.ALAP);
    }

    private String sorBeolvas() {
        if (!sc.hasNextLine()) {
            System.exit(0);
        }
        return sc.nextLine().trim();
    }

    private int szamotKer(int min, int max) {
        while (true) {
            System.out.print(Kinezet.CIAN + "> " + Kinezet.ALAP);
            String sor = sorBeolvas();
            try {
                int szam = Integer.parseInt(sor);
                if (szam >= min && szam <= max) {
                    return szam;
                }
            } catch (NumberFormatException e) {
            }
            hiba("Kérlek, " + min + " és " + max + " közötti számot adj meg!");
        }
    }
}
