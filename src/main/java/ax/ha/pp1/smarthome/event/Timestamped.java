package ax.ha.pp1.smarthome.event;

import java.time.LocalDateTime;

/**
 * Something that happened at a certain time. Implemented by events that can
 * be logged in an EventLog.
 */
public interface Timestamped {
    LocalDateTime time();
}
