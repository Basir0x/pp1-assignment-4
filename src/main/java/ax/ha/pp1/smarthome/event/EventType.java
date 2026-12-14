package ax.ha.pp1.smarthome.event;

// Del B1. Kodskelett: värdena finns, men inte texterna.
// Lägg till ett fält och en konstruktor, och skriv metoden label() så att den
// returnerar den svenska texten för varje värde, enligt tabellen i instruktionen.
public enum EventType {
    TURNED_ON,
    TURNED_OFF,
    DIMMED,
    TEMPERATURE_SET,
    LOCKED,
    UNLOCKED,
    ARMED,
    DISARMED,
    MOTION,
    OPENING_SET;

    public String label() {
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
