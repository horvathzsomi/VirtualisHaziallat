public class Kutya extends Haziallat {

    public Kutya(String nev) {
        super(nev);
    }

    @Override
    public String getFaj() {
        return "Kutya";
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
        energia = korlat(energia - 10);
        kedv = korlat(kedv + 15);
        return nev + " pacsit ad, aztán megpördül! " + hang();
    }
}
