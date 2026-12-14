# Del A: Granskning av koden i `review/`

Gör del A **utan AI**. Checka in svaren innan du rättar koden.

Fyll i en rad per fel. "Symptom" är vad som syns när man kör `Demo` eller använder klassen. "Orsak" förklarar varför det blir så. "Rättning" beskriver hur du rättar felet.

| Nr | Fil och rad | Symptom | Orsak | Rättning |
|---|---|---|---|---|
| 1 |SmartPlug.java / 44 och 49 |om lägger man kettle i en HashSet, slår på den, och plugs.contains(kettle) svarar false. Det är samma objekt och samma referens, men mängden hittar det inte. remove misslyckas av samma skäl. Dessutom räknas två pluggar med samma id som olika bara för att den ena är på och den andra av. | en HashSet letar inte igenom alla objekt. Den räknar ut en hash av objektet, går till den "hyllan", och letar bara där.| ta bort on från båda, rader 44 och 49|
| 2 |Schedule.java / 6 och 8-12 |Både Morgon och Kväll innehåller bedroom-heater. |Recordet sparar referensen till listan och inte en kopia. När ids.add("bedroom-heater") körs ändras samma lista som Morgon redan pekar på. |Kopiera listan i konstruktorn: plugIds = List.copyOf(plugIds);|
| 3 | | | | |
| 4 | | | | |
| 5 | | | | |

## Hur hittade du felen? 

(Några meningar: körde du `Demo`, läste du varningarna från kompilatorn, skrev du egna tester?)
