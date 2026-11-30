package hu.horvathzsombor.haziallat.domain;

public class Eredmeny implements Comparable<Eredmeny> {

    private final String nev;
    private final AllatTipus tipus;
    private final int napok;
    private final boolean gyozelem;

    public Eredmeny(String nev, AllatTipus tipus, int napok, boolean gyozelem) {
        if (nev == null || nev.isBlank() || nev.contains(";")) {
            throw new IllegalArgumentException("Érvénytelen név az eredményben.");
        }
        if (tipus == null) {
            throw new IllegalArgumentException("Az eredményhez kell állattípus.");
        }
        if (napok < 0) {
            throw new IllegalArgumentException("A napok száma nem lehet negatív.");
        }
        this.nev = nev;
        this.tipus = tipus;
        this.napok = napok;
        this.gyozelem = gyozelem;
    }

    @Override
    public int compareTo(Eredmeny masik) {
        int napSzerint = Integer.compare(masik.napok, this.napok);
        if (napSzerint != 0) {
            return napSzerint;
        }
        return this.nev.compareTo(masik.nev);
    }

    public String getNev() {
        return nev;
    }

    public AllatTipus getTipus() {
        return tipus;
    }

    public int getNapok() {
        return napok;
    }

    public boolean isGyozelem() {
        return gyozelem;
    }
}
