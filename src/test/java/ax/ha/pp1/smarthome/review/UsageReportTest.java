package ax.ha.pp1.smarthome.review;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UsageReportTest {

    @Test
    void sameUsageIsTrueForTwoLargeCounts() {
        UsageReport report = new UsageReport();
        for (int i = 0; i < 200; i++) {
            report.record("kitchen-kettle");
            report.record("bedroom-heater");
        }

        assertTrue(report.sameUsage("kitchen-kettle", "bedroom-heater"));
    }

    @Test
    void removeUnusedRemovesOnlyTheUnusedPlugs() {
        UsageReport report = new UsageReport();
        report.addPlug(new SmartPlug("used", "Kök"));
        report.addPlug(new SmartPlug("unused", "Hall"));
        report.record("used");

        report.removeUnused();

        assertEquals(1, report.getPlugs().size());
    }
}
