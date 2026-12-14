package ax.ha.pp1.smarthome.event;

import java.time.LocalDateTime;

// Del B2. Lägg till felkontrollen enligt instruktionen. 
public record DeviceEvent(String deviceId, LocalDateTime time, EventType type,
                          double energyWh)
        implements Timestamped {

    public DeviceEvent {
        if (deviceId == null || deviceId.isBlank()) {
            throw new IllegalArgumentException("Enhets-id saknas");
        }
        if (time == null) {
            throw new IllegalArgumentException("Tid saknas");
        }
        if (type == null) {
            throw new IllegalArgumentException("Händelsetyp saknas");
        }
        if (energyWh < 0) {
            throw new IllegalArgumentException("Energin får inte vara negativ");
        }
    }
}
