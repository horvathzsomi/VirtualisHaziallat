# v1.0.0

## Elkészült funkciók

- Három állatfaj (kutya, macska, sárkány), mindegyik saját viselkedéssel, rajzzal és animációval
- Etetés, játék (bújócska), alvás, fürdetés, gyógyítás, trükk
- Pénzszerzés munkával, bolt, leltár
- Betegség, véletlen események, győzelem 20 nap után, vereség 0 egészségnél
- Mentés és folytatás (`mentes.txt`)
- Rendezett toplista a befejezett játékokról (`toplista.txt`)
- Saját kivétel a pénzhiányra (`NincsElegPenzException`)
- Factory tervezési minta az állatok létrehozására (`AllatFactory`)
- Maven build, 33 JUnit teszt
- Dokumentáció: README, UML osztálydiagram, user story-k

## Ismert korlátok

- Csak egy mentési hely van.
- A sikertelen művelet is elvisz egy kört.
- A konzolos vezérlő (`Jatek`) nincs unit tesztelve.
- A színekhez és az animációhoz ANSI kódokat ismerő terminál kell.
