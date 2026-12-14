package ax.ha.pp1.smarthome.event;

import java.util.List;

// Del B3. Kodskelett: signaturerna finns, men inga fält och ingen implementation.
// Vilka fält klassen behöver bestämmer du själv. Signaturerna får inte ändras.
// Javadoc skriver du i del D.
public class EventLog<T extends Timestamped> {

    public void add(T event) {
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    public int size() {
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    public List<T> all() {
        throw new UnsupportedOperationException("Inte implementerad än");
    }

    public List<T> latest(int n) {
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
