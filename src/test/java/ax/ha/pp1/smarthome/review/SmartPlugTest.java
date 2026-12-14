package ax.ha.pp1.smarthome.review;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SmartPlugTest {

    @Test
    void contactIsStillFoundInSetAfterBeingTurnedOn() {
        Set<SmartPlug> plugs = new HashSet<>();
        SmartPlug kettle = new SmartPlug("kitchen-kettle", "Kök");

        plugs.add(kettle);
        kettle.turnOn();

        assertTrue(plugs.contains(kettle));
    }
}
