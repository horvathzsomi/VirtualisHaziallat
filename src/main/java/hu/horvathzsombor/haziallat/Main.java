package hu.horvathzsombor.haziallat;

import hu.horvathzsombor.haziallat.persistence.JatekTarolo;
import hu.horvathzsombor.haziallat.persistence.ToplistaTarolo;
import hu.horvathzsombor.haziallat.service.Jatek;
import hu.horvathzsombor.haziallat.ui.AllatNezet;
import hu.horvathzsombor.haziallat.ui.Konzol;

import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {
        JatekTarolo tarolo = new JatekTarolo(Path.of("mentes.txt"));
        ToplistaTarolo toplistaTarolo = new ToplistaTarolo(Path.of("toplista.txt"));
        Jatek jatek = new Jatek(new Konzol(), new AllatNezet(), tarolo, toplistaTarolo);
        jatek.indit();
    }
}
