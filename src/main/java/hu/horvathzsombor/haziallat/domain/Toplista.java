package hu.horvathzsombor.haziallat.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Toplista {

    private final List<Eredmeny> eredmenyek = new ArrayList<>();

    public void hozzaad(Eredmeny eredmeny) {
        if (eredmeny == null) {
            throw new IllegalArgumentException("Az eredmény nem lehet üres.");
        }
        eredmenyek.add(eredmeny);
        Collections.sort(eredmenyek);
    }

    public List<Eredmeny> legjobbak(int db) {
        return List.copyOf(eredmenyek.subList(0, Math.min(db, eredmenyek.size())));
    }

    public List<Eredmeny> osszes() {
        return Collections.unmodifiableList(eredmenyek);
    }
}
