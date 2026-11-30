package hu.horvathzsombor.haziallat.persistence;

import hu.horvathzsombor.haziallat.domain.AllatTipus;
import hu.horvathzsombor.haziallat.domain.Eredmeny;
import hu.horvathzsombor.haziallat.domain.Toplista;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ToplistaTarolo {

    private static final String ELVALASZTO = ";";

    private final Path fajl;

    public ToplistaTarolo(Path fajl) {
        this.fajl = fajl;
    }

    public Toplista betolt() throws IOException {
        Toplista toplista = new Toplista();
        if (!Files.exists(fajl)) {
            return toplista;
        }
        try (BufferedReader olvaso = Files.newBufferedReader(fajl, StandardCharsets.UTF_8)) {
            String sor;
            while ((sor = olvaso.readLine()) != null) {
                if (sor.isBlank()) {
                    continue;
                }
                String[] a = sor.split(ELVALASZTO);
                toplista.hozzaad(new Eredmeny(a[0], AllatTipus.valueOf(a[1]),
                        Integer.parseInt(a[2]), Boolean.parseBoolean(a[3])));
            }
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            throw new IOException("A toplista fájl sérült.", e);
        }
        return toplista;
    }

    public void ment(Toplista toplista) throws IOException {
        try (BufferedWriter iro = Files.newBufferedWriter(fajl, StandardCharsets.UTF_8)) {
            for (Eredmeny e : toplista.osszes()) {
                iro.write(String.join(ELVALASZTO, e.getNev(), e.getTipus().name(),
                        String.valueOf(e.getNapok()), String.valueOf(e.isGyozelem())));
                iro.newLine();
            }
        }
    }
}
