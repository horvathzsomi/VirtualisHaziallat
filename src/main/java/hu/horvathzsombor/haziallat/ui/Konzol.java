package hu.horvathzsombor.haziallat.ui;

import java.util.Scanner;

public class Konzol {

    private final Scanner sc = new Scanner(System.in);

    public void kiir(String szoveg) {
        System.out.println(szoveg);
    }

    public void uzenet(String szoveg) {
        System.out.println(Kinezet.SARGA + "» " + szoveg + Kinezet.ALAP);
    }

    public void hiba(String szoveg) {
        System.out.println(Kinezet.PIROS + "» " + szoveg + Kinezet.ALAP);
    }

    public String szovegetKer(String kerdes) {
        System.out.print(kerdes);
        return sorBeolvas();
    }

    public int szamotKer(int min, int max) {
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

    private String sorBeolvas() {
        if (!sc.hasNextLine()) {
            System.exit(0);
        }
        return sc.nextLine().trim();
    }
}
