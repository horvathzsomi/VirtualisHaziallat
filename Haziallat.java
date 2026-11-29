public abstract class Haziallat {

    protected String nev;
    protected int ehseg;
    protected int kedv;
    protected int energia;
    protected int tisztasag;
    protected int egeszseg;
    protected int nap;
    protected boolean beteg;
    protected int etelATalban;

    public Haziallat(String nev) {
        this.nev = nev;
        ehseg = 20;
        kedv = 80;
        energia = 80;
        tisztasag = 100;
        egeszseg = 100;
    }

    public abstract String getFaj();
    public abstract String hang();
    public abstract String rajz(int kocka);
    public abstract String trukk();

    public void etet(int laktatas, int kedvBonusz) {
        ehseg = korlat(ehseg - laktatas);
        kedv = korlat(kedv + kedvBonusz);
        etelATalban = 3;
    }

    public boolean jatszik() {
        if (energia < 15) {
            return false;
        }
        kedv = korlat(kedv + 20);
        energia = korlat(energia - 15);
        ehseg = korlat(ehseg + 10);
        tisztasag = korlat(tisztasag - 10);
        return true;
    }

    public void alszik() {
        energia = 100;
        ehseg = korlat(ehseg + 15);
        if (!beteg && ehseg < 80) {
            egeszseg = korlat(egeszseg + 10);
        }
        nap++;
    }

    public String furdet() {
        tisztasag = 100;
        kedv = korlat(kedv - 5);
        return nev + " tiszta és illatos lett.";
    }

    public void gyogyit() {
        beteg = false;
        egeszseg = korlat(egeszseg + 30);
    }

    public void megbetegszik() {
        beteg = true;
    }

    public void kedvNovel(int mennyivel) {
        kedv = korlat(kedv + mennyivel);
    }

    public void elteltIdo() {
        ehseg = korlat(ehseg + 5);
        kedv = korlat(kedv - 3);
        energia = korlat(energia - 3);
        tisztasag = korlat(tisztasag - 4);

        if (ehseg >= 80) {
            egeszseg = korlat(egeszseg - 10);
        }
        if (tisztasag <= 20 || kedv <= 10) {
            egeszseg = korlat(egeszseg - 5);
        }
        if (beteg) {
            egeszseg = korlat(egeszseg - 8);
        }
    }

    public String hangulat() {
        if (beteg) {
            return Kinezet.PIROS + "beteg :(" + Kinezet.ALAP;
        }
        int atlag = ((100 - ehseg) + kedv + energia + tisztasag) / 4;
        if (atlag >= 70) {
            return Kinezet.ZOLD + "boldog :D" + Kinezet.ALAP;
        } else if (atlag >= 40) {
            return Kinezet.SARGA + "elvan :|" + Kinezet.ALAP;
        } else {
            return Kinezet.PIROS + "szomorú :(" + Kinezet.ALAP;
        }
    }

    public boolean el() {
        return egeszseg > 0;
    }

    public void allapotKiir() {
        System.out.println(Kinezet.VONAL);
        System.out.println("  " + Kinezet.VASTAG + nev + Kinezet.ALAP + "  |  " + getFaj() + "  |  " + nap + ". nap");
        System.out.println("  Hangulat: " + hangulat());
        System.out.println(Kinezet.VONAL);
        animacio();
        System.out.println();
        System.out.println("  Jóllakottság " + sav(100 - ehseg));
        System.out.println("  Kedv         " + sav(kedv));
        System.out.println("  Energia      " + sav(energia));
        System.out.println("  Tisztaság    " + sav(tisztasag));
        System.out.println("  Egészség     " + sav(egeszseg));
    }

    public void animacio() {
        int ismetles = Kinezet.SZINES ? 7 : 1;
        for (int i = 0; i < ismetles; i++) {
            String kep = rajz(i % 2);
            if (i > 0) {
                System.out.print(Kinezet.visszaFel(kep.split("\n").length));
            }
            System.out.println(kep);
            try {
                Thread.sleep(180);
            } catch (InterruptedException e) {
            }
            if (i % 2 == 1 && etelATalban > 0) {
                etelATalban--;
            }
        }
        etelATalban = 0;
    }

    protected String tal() {
        return " " + "o".repeat(etelATalban) + "_".repeat(3 - etelATalban) + " ";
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

    protected int korlat(int ertek) {
        return Math.max(0, Math.min(100, ertek));
    }

    public String getNev() {
        return nev;
    }

    public int getNap() {
        return nap;
    }

    public int getTisztasag() {
        return tisztasag;
    }

    public boolean isBeteg() {
        return beteg;
    }
}
