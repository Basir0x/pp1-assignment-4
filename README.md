# Inlämning 4: Smarta hemmet, del 2

Startkod för inlämning 4 i Programmeringsparadigmer 1. Hela uppgiftsbeskrivningen finns i Canvas. Kundens nya önskemål finns i `REQUIREMENTS.md`.

Projektet är ett Maven-projekt. Öppna mappen i IntelliJ IDEA, så känns det igen automatiskt.

| Var                                                                                              | Innehåll                                                                                         |
| ------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------ |
| `REQUIREMENTS.md`                                                                                | Kundens nya mejl                                                                                 |
| `data/events.csv`                                                                                | Hemcentralens händelser för november                                                             |
| `src/main/java/ax/ha/pp1/smarthome/event/Timestamped.java`                                       | Nytt gränssnitt för händelser. Ändra inte i det.                                                 |
| `src/main/java/ax/ha/pp1/smarthome/event/`, `statistics/` och `home/UnknownDeviceException.java` | Kodskelett för del B och den frivilliga delen D1, med de signaturer som lärarens tester använder |
| `src/main/java/ax/ha/pp1/smarthome/review/`                                                      | Koden som ska granskas i del A                                                                   |
| `src/test/java/ax/ha/pp1/smarthome/event/EventTest.java`, `statistics/StatisticsTest.java`       | Givna tester för del B. Ändra inte i dem.                                                        |
| `answers/`                                                                                       | Mallar för del A, del D och AI-loggen                                                            |

## Kom igång

1. Kopiera in `src/main/java` och `src/test/java` från din inlämning 3 (paketen är desamma), och `uml/` med klassdiagrammet. Behåll filerna som redan finns här, och kontrollera att `home/UnknownDeviceException.java` finns kvar bredvid din `Home`.
2. Kör testerna. Dina tester från inlämning 3 ska vara gröna; de givna testerna för del B är röda tills du har gjort del B. Checka in med meddelandet `Min lösning från inlämning 3`.

Vill du hellre bygga på lärarens referenslösning till inlämning 3 kopierar du in den från Canvas i steg 1 i stället.

## Arbetsordning

1. Del A: granska koden i `review/` **utan AI**. Skriv svaren i `answers/review.md` och checka in dem innan du rättar koden.
2. Del B: händelser, logg och statistik. Fyll i kodskeletten utan att ändra signaturerna, tills de givna testerna är gröna.
3. Del C: koppla in loggen och samlingarna i din egen lösning.
4. Del D: Javadoc och reflektion. Undantag och filläsning (D1) är frivillig.

Kör testerna genom att högerklicka på `src/test/java` och välja **Run 'All Tests'**, eller med `mvn test` i en terminal. Javadoc skapas i IntelliJ med **Tools → Generate JavaDoc…**.

Vid varje push kör GitHub `mvn test` automatiskt (`.github/workflows/tests.yml`). Resultatet syns som en grön bock eller ett rött kryss vid commiten, och under fliken **Actions** ser du vilket test som gick fel.
