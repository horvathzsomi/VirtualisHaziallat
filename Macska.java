public class Macska extends Haziallat {

    public Macska(String nev) {
        super(nev);
    }

    @Override
    public String getFaj() {
        return "Macska";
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
        kedv = korlat(kedv + 10);
        energia = korlat(energia + 10);
        return nev + " az öledbe ül és dorombol. Prrrr...";
    }

    @Override
    public String furdet() {
        tisztasag = 100;
        kedv = korlat(kedv - 20);
        return nev + " fújt egyet és megsértődött, de legalább tiszta. Fff!";
    }
}
