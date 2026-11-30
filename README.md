# Virtuális háziállat by Horváth Zsombor (DASSMQ)

Konzolos játék Javában. Választani lehet kutyát, macskát vagy sárkányt, és 20 napig kell életben tartani: etetni, játszani vele, altatni, fürdetni, és ha beteg, gyógyítani. Pénzt munkával lehet szerezni, a boltban lehet venni dolgokat. A játékot el lehet menteni, a befejezett játékok pedig toplistára kerülnek.

## Miért készült

Egy egyszerű játék annak, aki parancssorban szeretne rövid ideig játszani, és később folytatni. A cél, hogy az állat 20 napig életben maradjon úgy, hogy közben be kell osztani az időt és a pénzt.

## Ami kell hozzá

- Java 17 vagy újabb
- Maven

## Build és futtatás

```
mvn clean package
java -jar target/virtualis-haziallat.jar
```

Tesztek:

```
mvn test
```

Ha a színek helyett furcsa jelek jönnek, a `ui/Kinezet.java`-ban a `SZINES` legyen `false`.

## Használat

Indításkor:

```
  1  Új játék
  2  Mentett játék folytatása
  3  Toplista
  0  Kilépés
```

Játék közben:

```
  1  Etetés     4  Fürdetés    7  Munka
  2  Játék      5  Gyógyítás   8  Bolt
  3  Alvás      6  Trükk       9  Mentés
  0  Kilépés
```

Az alvás lépteti a napot. 20 nap után nyertél, ha az egészség 0 lesz, vége. A mentés a `mentes.txt`-be, a toplista a `toplista.txt`-be kerül.

## Követelmények

| Követelmény | Hol van |
|---|---|
| Egységbezárás | minden mező private, a konstruktorok ellenőrzik az adatokat, a pénz csak a `Gazdi.fizet()`-tel csökkenhet |
| Absztrakció | `Haziallat` absztrakt osztály |
| Öröklődés, polimorfizmus | `Kutya`, `Macska`, `Sarkany`; a `Macska` felülírja a `furdet()`-et, a `Sarkany` az `elteltIdo()`-t |
| Kapcsolatok | `Jatek` → `Haziallat`, `Gazdi`, `Toplista`; `Toplista` → 0..* `Eredmeny` |
| Kollekció, rendezés | `List<Eredmeny>`, `Map<String, Integer>`; az `Eredmeny` `Comparable` |
| Saját kivétel | `NincsElegPenzException` |
| Mentés | `JatekTarolo`, `ToplistaTarolo` (szöveges fájl, try-with-resources) |
| Tesztek | JUnit 5, 33 teszt |
| Build | Maven |

## Tervezési minta: Factory

Az állatot két helyen kell létrehozni: új játéknál és a mentés betöltésekor. Hogy ez ne legyen két helyen ugyanúgy megírva, az `AllatFactory.letrehoz(tipus, nev)` csinálja.

- `AllatFactory`: a gyár
- `Haziallat`: amit visszaad
- `Kutya`, `Macska`, `Sarkany`: amiket létrehoz
- `AllatTipus`: ez alapján dönt
- `Jatek`, `JatekTarolo`: ezek használják

Így a `Jatek` és a `JatekTarolo` nem függ a konkrét állatosztályoktól, és új állatnál csak az enumot, a gyárat és az új osztályt kell bővíteni.

## UML

![Osztálydiagram](docs/osztalydiagram.png)

Forrás: `docs/osztalydiagram.puml`. User story-k: `docs/user-stories.md`.

## Döntések és korlátok

Döntések:
- csomagok: `domain`, `service`, `persistence`, `ui`
- a domain osztályok nem írnak a konzolra
- a pénzhiány ellenőrzött kivétel, hogy kötelező legyen kezelni
- a mentés sima szöveges fájl, ezért a névben nem lehet `;`

Korlátok:
- csak egy mentés lehet
- ha nincs étel vagy gyógyszer, akkor is eltelik egy kör
- a `Jatek` osztály nincs unit tesztelve
- a színekhez ANSI kódokat ismerő terminál kell

## Készítette

Horváth Zsombor (DASSMQ)

## Licenc

MIT
