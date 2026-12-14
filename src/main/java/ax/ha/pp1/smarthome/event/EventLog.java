package ax.ha.pp1.smarthome.event;

import java.util.ArrayList;
import java.util.List;

// Del B3. Kodskelett: signaturerna finns, men inga fält och ingen implementation.
// Vilka fält klassen behöver bestämmer du själv. Signaturerna får inte ändras.
// Javadoc skriver du i del D.
public class EventLog<T extends Timestamped> {

    private final List<T> events = new ArrayList<>();

    public void add(T event) {
        if (event == null) {
            throw new IllegalArgumentException("Händelsen får inte vara null");
        }
        int index = 0;
        while (index < events.size() && !events.get(index).time().isAfter(event.time())) {
            index++;
        }
        events.add(index, event);
    }

    public int size() {
        return events.size();
    }

    public List<T> all() {
        return List.copyOf(events);
    }

    public List<T> latest(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n får inte vara negativt");
        }
        List<T> newestFirst = new ArrayList<>();
        for (int i = events.size() - 1; i >= 0 && newestFirst.size() < n; i--) {
            newestFirst.add(events.get(i));
        }
        return List.copyOf(newestFirst);
    }
}
