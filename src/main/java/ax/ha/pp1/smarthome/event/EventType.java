package ax.ha.pp1.smarthome.event;

// Del B1. Kodskelett: värdena finns, men inte texterna.
// Lägg till ett fält och en konstruktor, och skriv metoden label() så att den
// returnerar den svenska texten för varje värde, enligt tabellen i instruktionen.
public enum EventType {
    TURNED_ON("tändes"),
    TURNED_OFF("släcktes"),
    DIMMED("dimmades"),
    TEMPERATURE_SET("fick ny temperatur"),
    LOCKED("låstes"),
    UNLOCKED("låstes upp"),
    ARMED("aktiverades"),
    DISARMED("avaktiverades"),
    MOTION("upptäckte rörelse"),
    OPENING_SET("fick ny öppningsgrad");

    private final String label;

    EventType(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
