package ax.ha.pp1.smarthome.event;

// Del D1. Kodskelett: ett checked undantag för en rad som inte går att tolka.
// Signaturerna får inte ändras. Javadoc skriver du själv, med en motivering
// till varför undantaget är checked.
public class InvalidEventException extends Exception {

    public InvalidEventException(int lineNumber, String message, Throwable cause) {
        // TODO del D: meddelandet ska bli t.ex. "Rad 17: " följt av message,
        // och cause ska skickas med som orsak.
    }

    public int getLineNumber() {
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
