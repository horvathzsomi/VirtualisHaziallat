package hu.horvathzsombor.haziallat.domain;

public class Kutya extends Haziallat {

    public Kutya(String nev) {
        super(nev);
    }

    @Override
    public AllatTipus getTipus() {
        return AllatTipus.KUTYA;
    }

    @Override
    public String hang() {
        return "Vau vau!";
    }

    @Override
    public String rajz(int kocka) {
        String farok = (kocka == 0) ? "    ,    " : "   ,     ";
        return farok + "/-.\n"
             + "   ((___/ __>\n"
             + "   /      }\n"
             + "   \\ .--.(   " + tal() + "\n"
             + "    \\\\   \\\\  /___\\";
    }

    @Override
    public String trukk() {
        valtoztatEnergia(-10);
        valtoztatKedv(15);
        return getNev() + " pacsit ad, aztán megpördül! " + hang();
    }
}
