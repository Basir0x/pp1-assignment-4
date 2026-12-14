package ax.ha.pp1.smarthome.review;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScheduleTest {

    @Test
    void scheduleKeepsItsOwnCopyOfTheList() {
        List<String> ids = new ArrayList<>();
        ids.add("kitchen-kettle");
        Schedule morning = new Schedule("Morgon", ids);

        ids.add("bedroom-heater");

        assertEquals(1, morning.size());
    }
}
