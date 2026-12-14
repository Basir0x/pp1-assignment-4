package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.event.DeviceEvent;
import ax.ha.pp1.smarthome.event.EventLog;
import ax.ha.pp1.smarthome.event.EventType;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Det som alla enheter har gemensamt: ett id, ett namn och ett rum. En enhet kan beskriva sitt
 * läge som text, till exempel {@code Golvlampa (Vardagsrum): på, 60 %}.
 *
 * <p>Id:t är det som skiljer två enheter åt. Två lampor får heta samma sak om de sitter i olika rum,
 * men de får aldrig ha samma id.
 */
public abstract class Device {

    private final String id;
    private final String name;
    private final String room;
    private EventLog<DeviceEvent> log;

    /**
     * @throws IllegalArgumentException om id, namn eller rum saknas eller är tomt
     */
    protected Device(String id, String name, String room) {
        this.id = requireText(id, "Id");
        this.name = requireText(name, "Namn");
        this.room = requireText(room, "Rum");
    }

    public final String getId() {
        return id;
    }

    public final String getName() {
        return name;
    }

    public final String getRoom() {
        return room;
    }

    /** Namnet, rummet och läget i en rad, till exempel {@code Golvlampa (Vardagsrum): på, 60 %}. */
    public final String describe() {
        return name + " (" + room + "): " + state();
    }

    /** Läget som text, till exempel {@code på, 60 %}. Varje enhet beskriver sitt eget läge. */
    protected abstract String state();

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " får inte vara tomt");
        }
        return value;
    }

    /** Hemmet kopplar enheten till sin logg när enheten läggs till. */
    public void setLog(EventLog<DeviceEvent> log) {
        this.log = log;
    }

    /** Loggar en händelse för enheten, om den är kopplad till ett hem. */
    protected final void record(EventType type) {
        if (log != null) {
            log.add(new DeviceEvent(id, LocalDateTime.now(), type, 0));
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Device other)) {
            return false;
        }
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return describe();
    }
}
