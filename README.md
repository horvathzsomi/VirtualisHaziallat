# Virtuális háziállat by Horváth Zsombor (DASSMQ)

Ez egy konzolos játék Javában. Választasz egy állatot (kutya, macska vagy sárkány), elnevezed, és 20 napig életben kell tartanod. Etetni kell, játszani vele, altatni, fürdetni, és ha beteg lesz, akkor gyógyszer kell neki. Pénzt munkával lehet szerezni (fejben kell kiszámolni egy szorzást), és abból lehet venni a boltban kaját meg gyógyszert. A játékot el lehet menteni és később folytatni, a befejezett játékok pedig felkerülnek egy toplistára.

## Miről szól

Olyan rövid játékot akartam, amit parancssorban lehet játszani, és bármikor abba lehet hagyni. A nehézség az, hogy minden lépés után romlanak az állat értékei, szóval be kell osztani, mire költöd az időt és a pénzt.

## Mi kell a futtatáshoz

- Java 17 vagy úajbb
- Maven

## Fordítás és futtatás

```
mvn clean package
java -jar target/virtualis-haziallat.jar
```

A tesztek külön is futtathatók:

```
mvn test
```

Ha a konzolon a színek helyett fura karakterek jelennek meg, akkor a `ui/Kinezet.java`-ban a `SZINES`-t át kell írni `false`-ra.

## Hogyan kell játszani

Az elején ez a menü jön:

```
  1  Új játék
  2  Mentett játék folytatása
  3  Toplista
  0  Kilépés
```

Játék közben pedig ez:

```
  1  Etetés     4  Fürdetés    7  Munka
  2  Játék      5  Gyógyítás   8  Bolt
  3  Alvás      6  Trükk       9  Mentés
  0  Kilépés
```

Egy nap akkor telik el, amikor alszik az állat. Ha megvan a 20 nap, nyertél, ha az egészsége 0-ra megy le, vesztettél. A mentés a `mentes.txt`-be kerül, a toplista a `toplista.txt`-be.

## Mi hol van a kódban

| Követelmény | Hol |
|---|---|
| Egységbezárás | a mezők private-ok, a konstruktorok nem engednek rossz adatot (pl. üres név), a pénzt csak a `Gazdi.fizet()` vonhatja le |
| Absztrakció | `Haziallat` (absztrakt osztály) |
| Öröklődés, polimorfizmus | `Kutya`, `Macska`, `Sarkany`. A macska máshogy reagál a fürdetésre, a sárkány gyorsabban fárad |
| Kapcsolatok | a `Jatek`-nak van egy állata, egy gazdija és egy toplistája, a toplistában 0 vagy több eredmény van |
| Kollekció, rendezés | `List<Eredmeny>` és `Map<String, Integer>`, az `Eredmeny` `Comparable`, így rendezhető a toplista |
| Saját kivétel | `NincsElegPenzException`, ha nincs elég pénz vásárlásnál |
| Mentés | `JatekTarolo` és `ToplistaTarolo`, sima szöveges fájlba, try-with-resources-szal |
| Tesztek | JUnit 5, 33 teszt |
| Build | Maven |

## Tervezési minta: Factory

Állatot két helyen kell létrehozni: amikor új játékot kezdesz, és amikor betöltöd a mentést. Hogy ne kelljen mindkét helyre megírni ugyanazt a `switch`-et, csináltam egy `AllatFactory` osztályt, aminek a `letrehoz(tipus, nev)` metódusa a típus alapján visszaadja a megfelelő állatot.

Kik vesznek benne részt:
- `AllatFactory`: ez a gyár
- `Haziallat`: ilyen típust ad vissza
- `Kutya`, `Macska`, `Sarkany`: ezeket hozza létre
- `AllatTipus`: ez alapján dönti el, melyiket
- `Jatek` és `JatekTarolo`: ezek hívják

Az előnye, hogy a `Jatek` és a `JatekTarolo` nem is tud a konkrét állatokról, csak a `Haziallat`-ról. Ha új állatot akarok, csak csinálok egy új osztályt, beírom az enumba meg a gyárba, és a menüben magától megjelenik.

## UML

![Osztálydiagram](docs/osztalydiagram.png)

A diagram forrása a `docs/osztalydiagram.puml`, a user story-k a `docs/user-stories.md`-ben vannak.

## Döntések és ami még nem jó

Pár döntés:
- négy csomagra bontottam: `domain`, `service`, `persistence`, `ui`
- a domain osztályok nem írnak a konzolra, ezért könnyen tesztelhetők
- a pénzhiány ellenőrzött kivétel, így nem lehet elfelejteni lekezelni
- a mentés egyszerű szöveges fájl, ezért a névben nem lehet `;`

Ami még nem jó:
- csak egy mentés lehet egyszerre
- ha nincs étel vagy gyógyszer, akkor is eltelik egy kör
- a `Jatek` osztályhoz nincs unit teszt
- a színekhez olyan terminál kell, ami ismeri az ANSI kódokat

## Készítette

Horváth Zsombor (DASSMQ)

## Licenc

MIT
