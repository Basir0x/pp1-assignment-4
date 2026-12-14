package ax.ha.pp1.smarthome.event;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;

// Givna tester för del B1–B3. Ändra inte i dem. De är röda tills du har skrivit
// koden i del B. Du får lägga till fler tester i en egen testklass.
class EventTest {

    static LocalDateTime t(int day, int hour, int minute) {
        return LocalDateTime.of(2026, 11, day, hour, minute);
    }

    static DeviceEvent ev(String id, LocalDateTime time, EventType type, double wh) {
        return new DeviceEvent(id, time, type, wh);
    }

    // ---- EventType

    @Test
    void eventTypesHaveSwedishLabels() {
        assertEquals(10, EventType.values().length);
        assertEquals("tändes", EventType.TURNED_ON.label());
        assertEquals("släcktes", EventType.TURNED_OFF.label());
        assertEquals("låstes", EventType.LOCKED.label());
        assertEquals("fick ny öppningsgrad", EventType.OPENING_SET.label());
    }

    // ---- DeviceEvent and Alarm

    @Test
    void deviceEventsWithSameValuesAreEqual() {
        var a = ev("kitchen-ceiling", t(2, 7, 15), EventType.TURNED_ON, 0);
        var b = ev("kitchen-ceiling", t(2, 7, 15), EventType.TURNED_ON, 0);
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
        assertEquals(t(2, 7, 15), ((Timestamped) a).time());
    }

    @Test
    void deviceEventRejectsInvalidValues() {
        assertThrows(IllegalArgumentException.class, () -> ev(null, t(2, 7, 0), EventType.TURNED_ON, 0));
        assertThrows(IllegalArgumentException.class, () -> ev(" ", t(2, 7, 0), EventType.TURNED_ON, 0));
        assertThrows(IllegalArgumentException.class, () -> ev("a", null, EventType.TURNED_ON, 0));
        assertThrows(IllegalArgumentException.class, () -> ev("a", t(2, 7, 0), null, 0));
        assertThrows(IllegalArgumentException.class, () -> ev("a", t(2, 7, 0), EventType.TURNED_ON, -1));
    }

    @Test
    void deviceEventAcceptsZeroEnergy() {
        assertEquals(0.0, ev("a", t(2, 7, 0), EventType.LOCKED, 0).energyWh());
    }

    @Test
    void alarmRejectsMissingValues() {
        assertThrows(IllegalArgumentException.class, () -> new Alarm(null, t(5, 2, 14), "Hall"));
        assertThrows(IllegalArgumentException.class, () -> new Alarm("h-motion", null, "Hall"));
        assertThrows(IllegalArgumentException.class, () -> new Alarm("h-motion", t(5, 2, 14), null));
    }

    // ---- EventLog

    @Test
    void eventLogKeepsEventsInTimeOrder() {
        EventLog<DeviceEvent> log = new EventLog<>();
        var late = ev("a", t(3, 10, 0), EventType.TURNED_ON, 0);
        var early = ev("b", t(1, 10, 0), EventType.TURNED_ON, 0);
        var middle = ev("c", t(2, 10, 0), EventType.TURNED_ON, 0);
        log.add(late);
        log.add(early);
        log.add(middle);
        assertEquals(List.of(early, middle, late), log.all());
        assertEquals(3, log.size());
    }

    @Test
    void eventWithSameTimeIsPlacedAfterExisting() {
        EventLog<DeviceEvent> log = new EventLog<>();
        var first = ev("a", t(1, 10, 0), EventType.TURNED_ON, 0);
        var second = ev("b", t(1, 10, 0), EventType.TURNED_ON, 0);
        log.add(first);
        log.add(second);
        assertEquals(List.of(first, second), log.all());
    }

    @Test
    void eventLogCannotBeModifiedFromOutside() {
        EventLog<DeviceEvent> log = new EventLog<>();
        log.add(ev("a", t(1, 10, 0), EventType.TURNED_ON, 0));
        assertThrows(UnsupportedOperationException.class, () -> log.all().clear());
        assertThrows(IllegalArgumentException.class, () -> log.add(null));
        assertEquals(1, log.size());
    }

    @Test
    void latestGivesNewestFirst() {
        EventLog<DeviceEvent> log = new EventLog<>();
        var a = ev("a", t(1, 8, 0), EventType.TURNED_ON, 0);
        var b = ev("a", t(1, 9, 0), EventType.TURNED_OFF, 0);
        var c = ev("a", t(1, 10, 0), EventType.TURNED_ON, 0);
        log.add(a);
        log.add(b);
        log.add(c);
        assertEquals(List.of(c, b), log.latest(2));
        assertEquals(List.of(c, b, a), log.latest(10));
        assertEquals(List.of(), log.latest(0));
        assertThrows(IllegalArgumentException.class, () -> log.latest(-1));
    }

    @Test
    void eventLogWorksForAlarmsToo() {
        EventLog<Alarm> alarms = new EventLog<>();
        var night = new Alarm("h-motion", t(5, 2, 14), "Hall");
        var evening = new Alarm("h-motion", t(4, 21, 30), "Hall");
        alarms.add(night);
        alarms.add(evening);
        assertEquals(List.of(evening, night), alarms.all());
        assertEquals(List.of(night), alarms.latest(1));
    }
}
