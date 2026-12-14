package ax.ha.pp1.smarthome.statistics;

import ax.ha.pp1.smarthome.event.DeviceEvent;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Del B4. Kodskelett: signaturerna finns, men inga fält och ingen implementation.
// Vilka fält klassen behöver bestämmer du själv. Signaturerna får inte ändras.
// Din Comparator för mostUsed lägger du i en egen klass i det här paketet.
// Javadoc skriver du i del D.
public class Statistics {

    private final Map<String, String> roomById;
    private final List<DeviceEvent> events;

    public Statistics(Map<String, String> roomById, List<DeviceEvent> events) {
        this.roomById = Map.copyOf(roomById);
        this.events = List.copyOf(events);
    }

    public Map<String, Double> energyPerRoom() {
        Map<String, Double> energy = new TreeMap<>();
        for (String room : roomById.values()) {
            energy.putIfAbsent(room, 0.0);
        }
        for (DeviceEvent event : events) {
            String room = roomById.get(event.deviceId());
            if (room != null) {
                energy.merge(room, event.energyWh(), Double::sum);
            }
        }
        return energy;
    }

    public List<String> mostUsed(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n får inte vara negativt");
        }
        Map<String, Integer> counts = new HashMap<>();
        for (DeviceEvent event : events) {
            if (roomById.containsKey(event.deviceId())) {
                counts.merge(event.deviceId(), 1, Integer::sum);
            }
        }
        List<String> ids = new ArrayList<>(counts.keySet());
        ids.sort(new UsageComparator(counts));
        return List.copyOf(ids.subList(0, Math.min(n, ids.size())));
    }
}
