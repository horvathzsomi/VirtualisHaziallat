import java.util.HashMap;

public class Gazdi {

    public static final String TAP = "Táp";
    public static final String FALAT = "Jutalomfalat";
    public static final String GYOGYSZER = "Gyógyszer";

    private int penz;
    private HashMap<String, Integer> targyak = new HashMap<>();

    public Gazdi(int penz) {
        this.penz = penz;
    }

    public int getPenz() {
        return penz;
    }

    public void penztKap(int osszeg) {
        penz += osszeg;
    }

    public boolean fizet(int osszeg) {
        if (penz < osszeg) {
            return false;
        }
        penz -= osszeg;
        return true;
    }

    public void hozzaad(String targy, int db) {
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

    public void leltarKiir() {
        System.out.println("  Leltár: " + TAP + ": " + mennyi(TAP) + " db, "
                + FALAT + ": " + mennyi(FALAT) + " db, "
                + GYOGYSZER + ": " + mennyi(GYOGYSZER) + " db");
    }
}
