package hu.horvathzsombor.haziallat.domain;

public final class AllatFactory {

    private AllatFactory() {
    }

    public static Haziallat letrehoz(AllatTipus tipus, String nev) {
        if (tipus == null) {
            throw new IllegalArgumentException("Az állattípus nem lehet üres.");
        }
        switch (tipus) {
            case KUTYA:
                return new Kutya(nev);
            case MACSKA:
                return new Macska(nev);
            case SARKANY:
                return new Sarkany(nev);
            default:
                throw new IllegalArgumentException("Ismeretlen állattípus: " + tipus);
        }
    }
}
