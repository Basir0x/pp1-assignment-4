package ax.ha.pp1.smarthome.review;

import java.util.Objects;

/** A smart plug that can be switched on and off. */
public class SmartPlug {
    private final String id;
    private final String room;
    private boolean on;

    public SmartPlug(String id, String room) {
        this.id = id;
        this.room = room;
    }

    public String getId() {
        return id;
    }

    public String getRoom() {
        return room;
    }

    public boolean isOn() {
        return on;
    }

    public void turnOn() {
        on = true;
    }

    public void turnOff() {
        on = false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SmartPlug other)) {
            return false;
        }
        return id.equals(other.id) && on == other.on;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, on);
    }
}
