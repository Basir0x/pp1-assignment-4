package ax.ha.pp1.smarthome.event;

import java.time.LocalDateTime;

// Del B2. Lägg till felkontrollen enligt instruktionen. 
public record Alarm(String sensorId, LocalDateTime time, String room)
        implements Timestamped {
}
