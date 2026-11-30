package hu.horvathzsombor.haziallat.domain;

public enum AllatTipus {
    KUTYA("Kutya", "pacsit ad"),
    MACSKA("Macska", "utálja a fürdést"),
    SARKANY("Sárkány", "gyorsan elfárad");

    private final String nev;
    private final String leiras;

    AllatTipus(String nev, String leiras) {
        this.nev = nev;
        this.leiras = leiras;
    }

    public String getNev() {
        return nev;
    }

    public String getLeiras() {
        return leiras;
    }
}
