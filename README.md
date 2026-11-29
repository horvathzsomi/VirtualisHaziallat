[README.md](https://github.com/user-attachments/files/35572145/README.md)
# Virtuális háziállat

Egy egyszerű konzolos játék Javában. Választasz egy állatot (kutya, macska vagy sárkány), elnevezed, és 20 napig kell gondoskodni róla. Ha túléli a 20 napot, nyertél. Ha az egészsége 0-ra csökken, vége a játéknak.

## Mit lehet csinálni

- etetni (táp vagy jutalomfalat)
- játszani vele (bújócska)
- altatni (ez lépteti a napot)
- fürdetni
- gyógyítani, ha beteg
- trükköt csináltatni vele (mindegyik állatnak más)
- dolgozni, hogy legyen pénz
- vásárolni a boltban

Az állat mozog a képernyőn, és van egy tála, amiből megeszi az ételt.

## Futtatás

Java 11 vagy újabb kell hozzá.

```
javac *.java
java Main
```

## Fájlok

- `Main.java` – innen indul a program
- `Jatek.java` – a menü és a játék menete
- `Haziallat.java` – az állatok közös része (absztrakt osztály)
- `Kutya.java`, `Macska.java`, `Sarkany.java` – a három állat
- `Gazdi.java` – a pénz és a leltár
- `Kinezet.java` – színek és vonalak a kiíráshoz

Készítette: Horváth Zsombor (DASSMQ)
