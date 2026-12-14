package ax.ha.pp1.smarthome.event;

import java.time.LocalDateTime;

// Del B2. Lägg till felkontrollen enligt instruktionen. 
public record DeviceEvent(String deviceId, LocalDateTime time, EventType type,
                          double energyWh)
        implements Timestamped {
}
