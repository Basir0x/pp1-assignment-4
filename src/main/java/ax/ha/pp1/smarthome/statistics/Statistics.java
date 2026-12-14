package ax.ha.pp1.smarthome.statistics;

import ax.ha.pp1.smarthome.event.DeviceEvent;

import java.util.List;
import java.util.Map;

// Del B4. Kodskelett: signaturerna finns, men inga fält och ingen implementation.
// Vilka fält klassen behöver bestämmer du själv. Signaturerna får inte ändras.
// Din Comparator för mostUsed lägger du i en egen klass i det här paketet.
// Javadoc skriver du i del D.
public class Statistics {

    public Statistics(Map<String, String> roomById, List<DeviceEvent> events) {
        // TODO del B
    }

    public Map<String, Double> energyPerRoom() {
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    public List<String> mostUsed(int n) {
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
