public class Sarkany extends Haziallat {

    public Sarkany(String nev) {
        super(nev);
    }

    @Override
    public String getFaj() {
        return "Sárkány";
    }

    @Override
    public String hang() {
        return "Grrroaaar!";
    }

    @Override
    public String rajz(int kocka) {
        String tuz1 = (kocka == 0) ? "" : "  ~~";
        String tuz2 = (kocka == 0) ? "" : " ~~~>>";
        return "                __        _\n"
             + "              _/  \\    _(\\(o\n"
             + "             /     \\  /  _  ^^^o" + tuz1 + "\n"
             + "            /   !   \\/  ! '!!!v'" + tuz2 + "\n"
             + "           !  !  \\ _' ( \\____\n"
             + "           ! . \\ _!\\   \\===^\\)\n"
             + "            \\ \\_!  / __!\n"
             + "             \\!   /    \\\n"
             + "       (\\_      _/   _\\ )\n"
             + "        \\ ^^--^^ __-^ /(__     " + tal() + "\n"
             + "         ^^----^^    \"^--v'    /___\\";
    }

    @Override
    public String trukk() {
        energia = korlat(energia - 20);
        kedv = korlat(kedv + 25);
        return nev + " hatalmas tűzcsóvát fúj az égre! " + hang();
    }

    @Override
    public void elteltIdo() {
        super.elteltIdo();
        energia = korlat(energia - 3);
    }
}
