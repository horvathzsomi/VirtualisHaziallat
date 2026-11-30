package hu.horvathzsombor.haziallat.domain;

public class Macska extends Haziallat {

    public Macska(String nev) {
        super(nev);
    }

    @Override
    public AllatTipus getTipus() {
        return AllatTipus.MACSKA;
    }

    @Override
    public String hang() {
        return "Miaú!";
    }

    @Override
    public String rajz(int kocka) {
        String farok = (kocka == 0) ? "      \\" : "      /";
        String szem = (kocka == 0) ? "'" : "-";
        return farok + "    /\\\n"
             + "       )  ( " + szem + ")\n"
             + "      (  /  )   " + tal() + "\n"
             + "       \\(__)|   /___\\";
    }

    @Override
    public String trukk() {
        valtoztatKedv(10);
        valtoztatEnergia(10);
        return getNev() + " az öledbe ül és dorombol. Prrrr...";
    }

    @Override
    public String furdet() {
        super.furdet();
        valtoztatKedv(-15);
        return getNev() + " fújt egyet és megsértődött, de legalább tiszta. Fff!";
    }
}
