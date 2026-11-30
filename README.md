# Virtuális háziállat

Konzolos virtuális háziállat játék Javában. Választasz egy állatot (kutya, macska vagy sárkány), és 20 napig kell gondoskodni róla: etetni, játszani vele, altatni, fürdetni és gyógyítani. Pénzt munkával lehet szerezni, és azt a boltban lehet elkölteni. A játékot el lehet menteni és később folytatni, a befejezett játékok pedig rákerülnek a toplistára.

## A probléma

**Kinek szól:** azoknak, akik egy rövid, egyszerű, parancssorban futó játékot szeretnének, amit bármikor abbahagyhatnak és folytathatnak.

**Cél:** egy állatot életben tartani 20 napig úgy, hogy közben be kell osztani az időt (minden lépés után romlanak az állat értékei) és a pénzt (étel és gyógyszer kell).

**Mit old meg a program:** nyilvántartja az állat állapotát, a gazdi pénzét és tárgyait, minden lépés után kiszámolja az idő múlását, elmenti a félbehagyott játékot, és megjegyzi a korábbi eredményeket.

## Előfeltételek

- Java 17 vagy újabb (JDK)
- Maven 3.8 vagy újabb

## Build, futtatás, tesztek

```
mvn clean package
java -jar target/virtualis-haziallat.jar
```

A `mvn clean package` lefordítja a programot, lefuttatja a teszteket, és elkészíti a futtatható jar fájlt.

Csak a tesztek futtatása:

```
mvn test
```

Ha a színek helyett furcsa jelek jelennek meg a konzolon, a `ui/Kinezet.java` fájlban a `SZINES` értékét `false`-ra kell állítani.

## Használat

Indításkor a kezdőmenü jelenik meg:

```
  1  Új játék
  2  Mentett játék folytatása
  3  Toplista
  0  Kilépés
```

Új játéknál ki kell választani az állatot és meg kell adni a nevét. Utána minden körben az állat állapota és a menü látszik:

```
════════════════════════════════════════════
  Bodri  |  Kutya  |  3. nap
  Hangulat: boldog :D
════════════════════════════════════════════
    ,    /-.
   ((___/ __>
   /      }
   \ .--.(    ___
    \\   \\  /___\

  Jóllakottság ████████░░ 80
  Kedv         ███████░░░ 77
  Energia      ███████░░░ 77
  Tisztaság    █████████░ 96
  Egészség     ██████████ 100
────────────────────────────────────────────
  Pénz: 30 Ft
  1  Etetés     4  Fürdetés    7  Munka
  2  Játék      5  Gyógyítás   8  Bolt
  3  Alvás      6  Trükk       9  Mentés
  0  Kilépés
────────────────────────────────────────────
```

- Az **alvás** lépteti a napot. A 20. nap után nyersz, ha az állat egészsége 0-ra csökken, vége a játéknak.
- A **munkánál** egy szorzást kell kiszámolni, a jó válaszért pénz jár.
- A **bolt** és a **mentés** nem visz időt.
- Kilépéskor a program megkérdezi, hogy elmentse-e a játékot (`mentes.txt`). A befejezett játékok a `toplista.txt` fájlba kerülnek.

## Megvalósított követelmények

| Követelmény | Hol van a kódban |
|---|---|
| Egységbezárás | Minden mező `private`. A `Haziallat` és a `Gazdi` konstruktora ellenőrzi az adatokat (üres név, negatív pénz). A pénz csak a `Gazdi.fizet()` metóduson keresztül csökkenhet, a leltárt a `getTargyak()` csak olvasható formában adja ki. |
| Absztrakció | `domain/Haziallat` absztrakt osztály, absztrakt metódusai: `getTipus()`, `hang()`, `rajz()`, `trukk()`. |
| Öröklődés, polimorfizmus | `Kutya`, `Macska`, `Sarkany` extends `Haziallat`. A `Jatek` csak `Haziallat` típusként kezeli az állatot. Futás közben a fajtól függ, hogy a `trukk()`, a `furdet()` (a `Macska` felülírja) és az `elteltIdo()` (a `Sarkany` felülírja) mit csinál. |
| Kapcsolatok | `Jatek` 1 → 0..1 `Haziallat`, 1 → 0..1 `Gazdi`, 1 → 1 `Toplista`. `Toplista` 1 ◇→ 0..* `Eredmeny` (aggregáció). `Gazdi` 1 → 0..* tárgy (`Map`). |
| Generikus kollekció, rendezés | `Toplista`: `List<Eredmeny>` (`ArrayList`). `Gazdi`: `Map<String, Integer>`. Rendezés: az `Eredmeny` megvalósítja a `Comparable<Eredmeny>` interfészt, a `Toplista` `Collections.sort()`-tal rendez. |
| Kivételek | Saját ellenőrzött kivétel: `domain/NincsElegPenzException` (a gazdi nem költhet több pénzt, mint amennyi van). A bemenetet a `Konzol.szamotKer()` ellenőrzi. A sérült mentést a tárolók `IOException`-nel jelzik, a program nem omlik össze. |
| Perzisztencia | `persistence/JatekTarolo` (félbehagyott játék) és `persistence/ToplistaTarolo` (eredmények), szöveges fájlok, try-with-resources. |
| Tesztek | JUnit 5, 33 teszt a `src/test/java` mappában (`mvn test`). |
| Build | Maven (`pom.xml`), futtatható jar. |

## Tervezési minta: Factory

**A probléma:** állatot két helyen kell létrehozni: új játék indításakor (a felhasználó választása alapján) és mentés betöltésekor (a fájlban tárolt típus alapján). Ha mindkét helyen `if`/`switch` döntené el, hogy `new Kutya(...)`, `new Macska(...)` vagy `new Sarkany(...)` kell, akkor ugyanaz a döntés két helyen szerepelne, és mindkét hely függne a konkrét osztályoktól.

**A megoldás:** a `domain/AllatFactory` osztály `letrehoz(AllatTipus tipus, String nev)` metódusa az egyetlen hely, ahol konkrét állatobjektum készül.

**Résztvevő osztályok (lásd az UML diagramon):**
- `AllatFactory`: a gyár
- `Haziallat`: az absztrakt termék, ezt kapják vissza a hívók
- `Kutya`, `Macska`, `Sarkany`: a konkrét termékek
- `AllatTipus`: a típus, ami alapján a gyár dönt
- `Jatek` (új játék) és `JatekTarolo` (betöltés): a kliensek

**Előny:** a `Jatek` és a `JatekTarolo` nem ismeri a konkrét állatosztályokat, csak a `Haziallat`-ot és az `AllatTipus`-t. Új faj felvételekor elég egy új osztály, egy új érték az `AllatTipus` enumban és egy új ág a gyárban. A menü magától bővül, mert az `AllatTipus.values()` listából épül fel.

## UML osztálydiagram

![Osztálydiagram](docs/osztalydiagram.png)

A diagram szerkeszthető forrása: [`docs/osztalydiagram.puml`](docs/osztalydiagram.puml) (PlantUML).

A user story-k: [`docs/user-stories.md`](docs/user-stories.md)

## Tervezési döntések

- **Rétegek csomagokban:** `domain` (az állatok, a gazdi, a toplista és a szabályaik), `service` (a játék menete), `persistence` (fájlba mentés), `ui` (konzolos be- és kimenet, rajzolás). A domain osztályok nem írnak a konzolra, ezért tesztelhetők.
- **Absztrakt osztály interfész helyett:** az állatoknak közös adataik és közös kódjuk is van (`etet()`, `alszik()`, `elteltIdo()`), ezt egy absztrakt osztály egyszer tárolja.
- **Az alosztályok sem írják közvetlenül a mezőket:** a `Haziallat` mezői `private`-ok, az alosztályok a `valtoztatKedv()` és a `valtoztatEnergia()` metódust használják, ami 0 és 100 között tartja az értékeket.
- **Ellenőrzött saját kivétel a pénzhiányra:** a fordító kikényszeríti, hogy a vásárlásnál a hívó kezelje az esetet.
- **Szöveges mentés pontosvesszővel:** egyszerű, emberi szemmel is olvasható formátum. Emiatt a név nem tartalmazhat pontosvesszőt (ezt a konstruktor ellenőrzi).
- **A tárolók kívülről kapják a fájl útvonalát** (a `Main` állítja össze), így a tesztek ideiglenes mappába menthetnek.
- **Animáció ANSI kódokkal:** két kép felváltva, a kurzor visszaléptetésével.

## Ismert korlátok

- Csak egy mentési hely van, az új mentés felülírja a régit.
- A sikertelen művelet (pl. etetés étel nélkül) is elvisz egy kört.
- A `Jatek` osztály (a konzolos vezérlés) nincs unit tesztelve, csak kézzel.
- A színekhez és az animációhoz ANSI kódokat ismerő terminál kell (pl. Windows Terminal, VS Code). Ha nem működnek, a `SZINES = false` kikapcsolja őket.
- Nincs grafikus felület.

Az elkészült funkciók listája a release note-ban van: [`docs/release-notes.md`](docs/release-notes.md)

## Projekt szerkezete

```
src/main/java/hu/horvathzsombor/haziallat/
  Main.java
  domain/       Haziallat, Kutya, Macska, Sarkany, AllatTipus, AllatFactory,
                Gazdi, NincsElegPenzException, Eredmeny, Toplista
  service/      Jatek
  persistence/  JatekTarolo, MentettJatek, ToplistaTarolo
  ui/           Konzol, AllatNezet, Kinezet
src/test/java/hu/horvathzsombor/haziallat/
  domain/       HaziallatTest, PolimorfizmusTest, AllatFactoryTest, GazdiTest, ToplistaTest
  persistence/  TarolokTest
docs/           osztalydiagram.puml, osztalydiagram.png, user-stories.md, release-notes.md
```

## Készítette

Horváth Zsombor (DASSMQ)

## Licenc

MIT, lásd a [LICENSE](LICENSE) fájlt.
