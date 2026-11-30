package hu.horvathzsombor.haziallat.domain;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Gazdi {

    public static final String TAP = "Táp";
    public static final String FALAT = "Jutalomfalat";
    public static final String GYOGYSZER = "Gyógyszer";

    private int penz;
    private final Map<String, Integer> targyak = new HashMap<>();

    public Gazdi(int penz) {
        if (penz < 0) {
            throw new IllegalArgumentException("A pénz nem lehet negatív.");
        }
        this.penz = penz;
    }

    public int getPenz() {
        return penz;
    }

    public void penztKap(int osszeg) {
        if (osszeg < 0) {
            throw new IllegalArgumentException("Negatív összeget nem lehet kapni.");
        }
        penz += osszeg;
    }

    public void fizet(int osszeg) throws NincsElegPenzException {
        if (osszeg < 0) {
            throw new IllegalArgumentException("Negatív összeget nem lehet fizetni.");
        }
        if (penz < osszeg) {
            throw new NincsElegPenzException(osszeg, penz);
        }
        penz -= osszeg;
    }

    public void hozzaad(String targy, int db) {
        if (db <= 0) {
            throw new IllegalArgumentException("A darabszámnak pozitívnak kell lennie.");
        }
        targyak.put(targy, mennyi(targy) + db);
    }

    public int mennyi(String targy) {
        return targyak.getOrDefault(targy, 0);
    }

    public boolean elhasznal(String targy) {
        if (mennyi(targy) == 0) {
            return false;
        }
        targyak.put(targy, mennyi(targy) - 1);
        return true;
    }

    public Map<String, Integer> getTargyak() {
        return Collections.unmodifiableMap(targyak);
    }
}
