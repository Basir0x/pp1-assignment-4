package ax.ha.pp1.smarthome.home;

import ax.ha.pp1.smarthome.capability.BatteryPowered;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.event.DeviceEvent;
import ax.ha.pp1.smarthome.event.EventLog;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Hemmet håller reda på alla enheter. Det avgör att varje id är unikt och kan hitta enheter med id,
 * med rum och efter batterinivå.
 *
 * <p>Hemmet känner inte till några konkreta enhetsklasser, bara {@link Device} och förmågorna.
 */
public class Home {

    /** Enheter som har mindre än så här många procent batteri kvar behöver nya batterier. */
    public static final int LOW_BATTERY_PERCENT = 20;

    // En LinkedHashMap behåller ordningen enheterna lades till i och ger snabb uppslagning på id.
    // Nyckeln är id, så två enheter med samma id kan inte finnas samtidigt.
    private final Map<String, Device> devicesById = new LinkedHashMap<>();
    private final EventLog<DeviceEvent> log = new EventLog<>();

    /**
     * Lägger till en enhet.
     *
     * @throws IllegalArgumentException om en enhet med samma id redan finns
     */
    public void addDevice(Device device) {
        if (device == null) {
            throw new IllegalArgumentException("Enheten får inte vara null");
        }
        if (devicesById.containsKey(device.getId())) {
            throw new IllegalArgumentException("Det finns redan en enhet med id " + device.getId());
        }
        device.setLog(log);
        devicesById.put(device.getId(), device);
    }

    /** Loggen med alla händelser som enheterna har skapat. */
    public EventLog<DeviceEvent> log() {
        return log;
    }

    /** Kartan id → rum som Statistics behöver. */
    public Map<String, String> roomsById() {
        Map<String, String> rooms = new LinkedHashMap<>();
        for (Device device : devicesById.values()) {
            rooms.put(device.getId(), device.getRoom());
        }
        return rooms;
    }

    /** Enheten med det id:t, eller null om hemmet inte har någon sådan enhet. */
    public Device findById(String id) {
        return devicesById.get(id);
    }

    /** Alla enheter i ett rum, i den ordning de lades till. */
    public List<Device> devicesInRoom(String room) {
        List<Device> inRoom = new ArrayList<>();
        for (Device device : devicesById.values()) {
            if (device.getRoom().equals(room)) {
                inRoom.add(device);
            }
        }
        return inRoom;
    }

    /** Alla enheter i hemmet, i den ordning de lades till. */
    public List<Device> devices() {
        return Collections.unmodifiableList(new ArrayList<>(devicesById.values()));
    }

    /** De batteridrivna enheter som har mindre än 20 procent batteri kvar. */
    public List<Device> lowBatteryDevices() {
        List<Device> low = new ArrayList<>();
        for (Device device : devicesById.values()) {
            if (device instanceof BatteryPowered battery && battery.getBatteryLevel() < LOW_BATTERY_PERCENT) {
                low.add(device);
            }
        }
        return low;
    }
}
