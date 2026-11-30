package hu.horvathzsombor.haziallat.ui;

public final class Kinezet {

    public static final boolean SZINES = true;

    public static final String ALAP   = SZINES ? "\u001B[0m"  : "";
    public static final String PIROS  = SZINES ? "\u001B[31m" : "";
    public static final String ZOLD   = SZINES ? "\u001B[32m" : "";
    public static final String SARGA  = SZINES ? "\u001B[33m" : "";
    public static final String CIAN   = SZINES ? "\u001B[36m" : "";
    public static final String VASTAG = SZINES ? "\u001B[1m"  : "";

    public static final String VONAL = CIAN + "═".repeat(44) + ALAP;
    public static final String VEKONY_VONAL = CIAN + "─".repeat(44) + ALAP;

    private Kinezet() {
    }

    public static String visszaFel(int sorok) {
        return "\u001B[" + sorok + "F\u001B[J";
    }
}
