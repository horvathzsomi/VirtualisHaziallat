package hu.horvathzsombor.haziallat;

import hu.horvathzsombor.haziallat.service.Jatek;
import hu.horvathzsombor.haziallat.ui.AllatNezet;
import hu.horvathzsombor.haziallat.ui.Konzol;

public class Main {

    public static void main(String[] args) {
        Jatek jatek = new Jatek(new Konzol(), new AllatNezet());
        jatek.indit();
    }
}
