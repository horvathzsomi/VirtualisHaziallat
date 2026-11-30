package hu.horvathzsombor.haziallat.persistence;

import hu.horvathzsombor.haziallat.domain.Gazdi;
import hu.horvathzsombor.haziallat.domain.Haziallat;

public class MentettJatek {

    private final Haziallat allat;
    private final Gazdi gazdi;

    public MentettJatek(Haziallat allat, Gazdi gazdi) {
        this.allat = allat;
        this.gazdi = gazdi;
    }

    public Haziallat getAllat() {
        return allat;
    }

    public Gazdi getGazdi() {
        return gazdi;
    }
}
