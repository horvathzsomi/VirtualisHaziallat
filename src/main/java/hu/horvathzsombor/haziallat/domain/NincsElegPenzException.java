package hu.horvathzsombor.haziallat.domain;

public class NincsElegPenzException extends Exception {

    private final int hiany;

    public NincsElegPenzException(int ar, int penz) {
        super("Nincs elég pénzed: " + ar + " Ft kellene, de csak " + penz + " Ft van.");
        this.hiany = ar - penz;
    }

    public int getHiany() {
        return hiany;
    }
}
