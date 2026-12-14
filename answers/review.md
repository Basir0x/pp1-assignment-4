# Del A: Granskning av koden i `review/`

Gör del A **utan AI**. Checka in svaren innan du rättar koden.

Fyll i en rad per fel. "Symptom" är vad som syns när man kör `Demo` eller använder klassen. "Orsak" förklarar varför det blir så. "Rättning" beskriver hur du rättar felet.

| Nr | Fil och rad | Symptom | Orsak | Rättning |
|---|---|---|---|---|
| 1 |SmartPlug.java / 44 och 49 |om lägger man kettle i en HashSet, slår på den, och plugs.contains(kettle) svarar false. Det är samma objekt och samma referens, men mängden hittar det inte. remove misslyckas av samma skäl. Dessutom räknas två pluggar med samma id som olika bara för att den ena är på och den andra av. | en HashSet letar inte igenom alla objekt. Den räknar ut en hash av objektet, går till den "hyllan", och letar bara där.| ta bort on från båda, rader 44 och 49|
| 2 |Schedule.java / 6 och 8-12 |Både Morgon och Kväll innehåller bedroom-heater. |Recordet sparar referensen till listan och inte en kopia. När ids.add("bedroom-heater") körs ändras samma lista som Morgon redan pekar på. |Kopiera listan i konstruktorn: plugIds = List.copyOf(plugIds);|
| 3 | `UsageReport.java` / 31–32 | `Lika använda? false` fast båda använts 200 gånger. | `counts.get(a)` och `counts.get(b)` ger två `Integer`-objekt, och `==` jämför referenser och inte värden. Java återanvänder bara −128 till 127, så för 200 blir samma tal två olika objekt (F10 s. 28). | Jämför värdena: `return count(a) == count(b);` |
| 4 | `UsageReport.java` / 37–42 | `ConcurrentModificationException` när `removeUnused` körs. | for-each använder en iterator i hemlighet, och listan ändras med `plugs.remove` inuti loopen. Nästa steg i iteratorn kastar (F10 s. 9). | Ta bort via `removeIf`: `plugs.removeIf(plug -> count(plug.getId()) == 0);` |
| 5 | `UsageReport.java` / 11 och 17 | Kompilatorn varnar för unchecked och raw types, och `getPlugs()` ger en lista utan typ som anroparen måste casta. | `List plugs = new ArrayList();` är en raw type. Kompilatorn vet inte vad listan innehåller och kan därför inte kontrollera den (F10 s. 20). | Typa listan: `List<SmartPlug> plugs = new ArrayList<>();` och `public List<SmartPlug> getPlugs()`. Då behövs ingen cast i `removeUnused` heller. |

## Hur hittade du felen? 

Jag körde `Demo` och jämförde utskriften med vad som borde ha hänt. Fyra fel syntes där, och det femte syntes som en varning från kompilatorn. Sedan gick jag igenom föreläsningarna och kände igen varje fel: F09 s. 12 om fält som ändras i `hashCode` gav `SmartPlug`, F09 s. 18 om en lista i ett record gav `Schedule`, F10 s. 28 om `==` på `Integer` gav `sameUsage`, F10 s. 9 om att ta bort i en for-each gav `removeUnused`, och F10 s. 20 om raw types gav det femte.
