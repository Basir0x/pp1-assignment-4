package ax.ha.pp1.smarthome.statistics;

import static org.junit.jupiter.api.Assertions.*;

import ax.ha.pp1.smarthome.event.DeviceEvent;
import ax.ha.pp1.smarthome.event.EventType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

// Givna tester för del B4. Ändra inte i dem. De är röda tills du har skrivit
// Statistics och din Comparator. Du får lägga till fler tester i en egen testklass.
class StatisticsTest {

    static LocalDateTime t(int day, int hour, int minute) {
        return LocalDateTime.of(2026, 11, day, hour, minute);
    }

    static DeviceEvent ev(String id, LocalDateTime time, EventType type, double wh) {
        return new DeviceEvent(id, time, type, wh);
    }

    static Map<String, String> smallHome() {   // id → room, as the home gives it to Statistics
        return Map.of(
                "kitchen-ceiling", "Kök",
                "hall-ceiling", "Hall",
                "hall-door", "Hall",
                "bedroom-therm", "Sovrum");
    }

    static List<DeviceEvent> smallEvents() {
        return List.of(
                ev("kitchen-ceiling", t(2, 7, 0), EventType.TURNED_ON, 0),
                ev("kitchen-ceiling", t(2, 8, 0), EventType.TURNED_OFF, 12),
                ev("hall-ceiling", t(2, 17, 0), EventType.TURNED_ON, 0),
                ev("hall-ceiling", t(2, 23, 0), EventType.TURNED_OFF, 54),
                ev("hall-door", t(2, 23, 5), EventType.LOCKED, 0),
                ev("kitchen-ceiling", t(3, 7, 0), EventType.TURNED_ON, 0),
                ev("kitchen-ceiling", t(3, 8, 0), EventType.TURNED_OFF, 12.5),
                ev("garage", t(3, 22, 0), EventType.TURNED_OFF, 11000));
    }

    @Test
    void energyPerRoomSumsEveryRoomAndSkipsUnknownDevices() {
        Map<String, Double> energy = new Statistics(smallHome(), smallEvents()).energyPerRoom();
        assertEquals(24.5, energy.get("Kök"), 1e-9);
        assertEquals(54.0, energy.get("Hall"), 1e-9);
        assertEquals(0.0, energy.get("Sovrum"), 1e-9);
        assertEquals(3, energy.size());
    }

    @Test
    void energyPerRoomIsSortedByRoomName() {
        Map<String, Double> energy = new Statistics(smallHome(), smallEvents()).energyPerRoom();
        assertEquals(List.of("Hall", "Kök", "Sovrum"), List.copyOf(energy.keySet()));
    }

    @Test
    void mostUsedSortsByCountThenById() {
        var stats = new Statistics(smallHome(), smallEvents());
        assertEquals(List.of("kitchen-ceiling", "hall-ceiling", "hall-door"), stats.mostUsed(3));
        assertEquals(List.of("kitchen-ceiling"), stats.mostUsed(1));
        assertEquals(List.of("kitchen-ceiling", "hall-ceiling", "hall-door"), stats.mostUsed(10));
        assertEquals(List.of(), stats.mostUsed(0));
        assertThrows(IllegalArgumentException.class, () -> stats.mostUsed(-1));
    }

    @Test
    void mostUsedBreaksTiesAlphabetically() {
        var events = List.of(
                ev("kitchen-ceiling", t(2, 7, 0), EventType.TURNED_ON, 0),
                ev("hall-ceiling", t(2, 7, 0), EventType.TURNED_ON, 0));
        assertEquals(List.of("hall-ceiling", "kitchen-ceiling"), new Statistics(smallHome(), events).mostUsed(2));
    }
}
