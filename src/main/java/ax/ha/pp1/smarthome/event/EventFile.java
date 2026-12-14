package ax.ha.pp1.smarthome.event;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

// Del D1. Kodskelett: läser hemcentralens fil. Klassen har bara statiska metoder,
// precis som Math, så den privata konstruktorn hindrar att någon skapar objekt.
// Metoderna anropas direkt på klassen: EventFile.parse(...) och EventFile.read(...).
// Signaturerna får inte ändras. Javadoc skriver du själv.
public class EventFile {

    private EventFile() {
    }

    public static DeviceEvent parse(String line, int lineNumber)
            throws InvalidEventException {
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    public static List<DeviceEvent> read(Path file, List<String> errors)
            throws IOException {
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
