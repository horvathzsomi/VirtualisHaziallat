package hu.horvathzsombor.haziallat.ui;

import hu.horvathzsombor.haziallat.domain.Haziallat;

public class AllatNezet {

    private static final int KEPKOCKAK = 7;
    private static final int VARAKOZAS_MS = 180;

    public void allapotKiir(Haziallat allat) {
        System.out.println(Kinezet.VONAL);
        System.out.println("  " + Kinezet.VASTAG + allat.getNev() + Kinezet.ALAP
                + "  |  " + allat.getFaj() + "  |  " + allat.getNap() + ". nap");
        System.out.println("  Hangulat: " + hangulatSzoveg(allat.hangulat()));
        System.out.println(Kinezet.VONAL);
        animacio(allat);
        System.out.println();
        System.out.println("  Jóllakottság " + sav(Haziallat.MAX - allat.getEhseg()));
        System.out.println("  Kedv         " + sav(allat.getKedv()));
        System.out.println("  Energia      " + sav(allat.getEnergia()));
        System.out.println("  Tisztaság    " + sav(allat.getTisztasag()));
        System.out.println("  Egészség     " + sav(allat.getEgeszseg()));
    }

    private void animacio(Haziallat allat) {
        int ismetles = Kinezet.SZINES ? KEPKOCKAK : 1;
        for (int i = 0; i < ismetles; i++) {
            String kep = allat.rajz(i % 2);
            if (i > 0) {
                System.out.print(Kinezet.visszaFel(kep.split("\n").length));
            }
            System.out.println(kep);
            varakozik();
            if (i % 2 == 1) {
                allat.eszikATalbol();
            }
        }
        allat.uritiATalat();
    }

    private void varakozik() {
        try {
            Thread.sleep(VARAKOZAS_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private String hangulatSzoveg(Haziallat.Hangulat hangulat) {
        switch (hangulat) {
            case BOLDOG:
                return Kinezet.ZOLD + "boldog :D" + Kinezet.ALAP;
            case ELVAN:
                return Kinezet.SARGA + "elvan :|" + Kinezet.ALAP;
            case SZOMORU:
                return Kinezet.PIROS + "szomorú :(" + Kinezet.ALAP;
            default:
                return Kinezet.PIROS + "beteg :(" + Kinezet.ALAP;
        }
    }

    private String sav(int ertek) {
        String szin;
        if (ertek >= 60) {
            szin = Kinezet.ZOLD;
        } else if (ertek >= 30) {
            szin = Kinezet.SARGA;
        } else {
            szin = Kinezet.PIROS;
        }
        int teli = ertek / 10;
        return szin + "█".repeat(teli) + "░".repeat(10 - teli) + Kinezet.ALAP + " " + ertek;
    }
}
