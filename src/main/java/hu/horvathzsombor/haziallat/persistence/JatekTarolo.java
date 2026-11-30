package hu.horvathzsombor.haziallat.persistence;

import hu.horvathzsombor.haziallat.domain.AllatFactory;
import hu.horvathzsombor.haziallat.domain.AllatTipus;
import hu.horvathzsombor.haziallat.domain.Gazdi;
import hu.horvathzsombor.haziallat.domain.Haziallat;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class JatekTarolo {

    private static final String ELVALASZTO = ";";

    private final Path fajl;

    public JatekTarolo(Path fajl) {
        this.fajl = fajl;
    }

    public boolean vanMentes() {
        return Files.exists(fajl);
    }

    public void ment(Haziallat allat, Gazdi gazdi) throws IOException {
        try (BufferedWriter iro = Files.newBufferedWriter(fajl, StandardCharsets.UTF_8)) {
            iro.write(String.join(ELVALASZTO,
                    allat.getTipus().name(),
                    allat.getNev(),
                    String.valueOf(allat.getEhseg()),
                    String.valueOf(allat.getKedv()),
                    String.valueOf(allat.getEnergia()),
                    String.valueOf(allat.getTisztasag()),
                    String.valueOf(allat.getEgeszseg()),
                    String.valueOf(allat.getNap()),
                    String.valueOf(allat.isBeteg())));
            iro.newLine();
            iro.write(String.valueOf(gazdi.getPenz()));
            iro.newLine();
            for (Map.Entry<String, Integer> targy : gazdi.getTargyak().entrySet()) {
                if (targy.getValue() > 0) {
                    iro.write(targy.getKey() + ELVALASZTO + targy.getValue());
                    iro.newLine();
                }
            }
        }
    }

    public MentettJatek betolt() throws IOException {
        try (BufferedReader olvaso = Files.newBufferedReader(fajl, StandardCharsets.UTF_8)) {
            String[] a = kotelezoSor(olvaso).split(ELVALASZTO);
            Haziallat allat = AllatFactory.letrehoz(AllatTipus.valueOf(a[0]), a[1]);
            allat.visszaallit(Integer.parseInt(a[2]), Integer.parseInt(a[3]), Integer.parseInt(a[4]),
                    Integer.parseInt(a[5]), Integer.parseInt(a[6]), Integer.parseInt(a[7]),
                    Boolean.parseBoolean(a[8]));

            Gazdi gazdi = new Gazdi(Integer.parseInt(kotelezoSor(olvaso)));
            String sor;
            while ((sor = olvaso.readLine()) != null) {
                if (sor.isBlank()) {
                    continue;
                }
                String[] t = sor.split(ELVALASZTO);
                gazdi.hozzaad(t[0], Integer.parseInt(t[1]));
            }
            return new MentettJatek(allat, gazdi);
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            throw new IOException("A mentés sérült, nem lehet betölteni.", e);
        }
    }

    public void torol() throws IOException {
        Files.deleteIfExists(fajl);
    }

    private static String kotelezoSor(BufferedReader olvaso) throws IOException {
        String sor = olvaso.readLine();
        if (sor == null) {
            throw new IOException("A mentés hiányos.");
        }
        return sor;
    }
}
