package hu.horvathzsombor.haziallat.domain;

public abstract class Haziallat {

    public static final int MAX = 100;

    public enum Hangulat { BOLDOG, ELVAN, SZOMORU, BETEG }

    private final String nev;
    private int ehseg;
    private int kedv;
    private int energia;
    private int tisztasag;
    private int egeszseg;
    private int nap;
    private boolean beteg;
    private int etelATalban;

    protected Haziallat(String nev) {
        if (nev == null || nev.isBlank()) {
            throw new IllegalArgumentException("Az állat neve nem lehet üres.");
        }
        if (nev.contains(";")) {
            throw new IllegalArgumentException("A név nem tartalmazhat pontosvesszőt.");
        }
        this.nev = nev.trim();
        ehseg = 20;
        kedv = 80;
        energia = 80;
        tisztasag = MAX;
        egeszseg = MAX;
    }

    public abstract AllatTipus getTipus();

    public abstract String hang();

    public abstract String rajz(int kocka);

    public abstract String trukk();

    public String getFaj() {
        return getTipus().getNev();
    }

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
        energia = MAX;
        ehseg = korlat(ehseg + 15);
        if (!beteg && ehseg < 80) {
            egeszseg = korlat(egeszseg + 10);
        }
        nap++;
    }

    public String furdet() {
        tisztasag = MAX;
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
        if (mennyivel < 0) {
            throw new IllegalArgumentException("A kedvet csak növelni lehet.");
        }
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

    public Hangulat hangulat() {
        if (beteg) {
            return Hangulat.BETEG;
        }
        int atlag = ((MAX - ehseg) + kedv + energia + tisztasag) / 4;
        if (atlag >= 70) {
            return Hangulat.BOLDOG;
        } else if (atlag >= 40) {
            return Hangulat.ELVAN;
        } else {
            return Hangulat.SZOMORU;
        }
    }

    public boolean el() {
        return egeszseg > 0;
    }

    public void visszaallit(int ehseg, int kedv, int energia, int tisztasag, int egeszseg, int nap, boolean beteg) {
        ellenoriz(ehseg);
        ellenoriz(kedv);
        ellenoriz(energia);
        ellenoriz(tisztasag);
        ellenoriz(egeszseg);
        if (nap < 0) {
            throw new IllegalArgumentException("A nap nem lehet negatív: " + nap);
        }
        this.ehseg = ehseg;
        this.kedv = kedv;
        this.energia = energia;
        this.tisztasag = tisztasag;
        this.egeszseg = egeszseg;
        this.nap = nap;
        this.beteg = beteg;
    }

    private static void ellenoriz(int ertek) {
        if (ertek < 0 || ertek > MAX) {
            throw new IllegalArgumentException("Érvénytelen érték: " + ertek);
        }
    }

    public void eszikATalbol() {
        if (etelATalban > 0) {
            etelATalban--;
        }
    }

    public void uritiATalat() {
        etelATalban = 0;
    }

    protected String tal() {
        return " " + "o".repeat(etelATalban) + "_".repeat(3 - etelATalban) + " ";
    }

    protected void valtoztatKedv(int mennyivel) {
        kedv = korlat(kedv + mennyivel);
    }

    protected void valtoztatEnergia(int mennyivel) {
        energia = korlat(energia + mennyivel);
    }

    private static int korlat(int ertek) {
        return Math.max(0, Math.min(MAX, ertek));
    }

    public String getNev() {
        return nev;
    }

    public int getEhseg() {
        return ehseg;
    }

    public int getKedv() {
        return kedv;
    }

    public int getEnergia() {
        return energia;
    }

    public int getTisztasag() {
        return tisztasag;
    }

    public int getEgeszseg() {
        return egeszseg;
    }

    public int getNap() {
        return nap;
    }

    public boolean isBeteg() {
        return beteg;
    }

    public int getEtelATalban() {
        return etelATalban;
    }
}
