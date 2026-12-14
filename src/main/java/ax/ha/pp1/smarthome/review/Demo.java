package ax.ha.pp1.smarthome.review;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Runs the examples. Compare the output with what you expect. */
public class Demo {

    public static void main(String[] args) {
        // 1. A plug in a set
        Set<SmartPlug> plugs = new HashSet<>();
        SmartPlug kettle = new SmartPlug("kitchen-kettle", "Kök");
        plugs.add(kettle);
        kettle.turnOn();
        System.out.println("Finns vattenkokaren? " + plugs.contains(kettle));

        // 2. Two schedules built from the same list.
        // The morning schedule should contain only the kettle,
        // the evening schedule both the kettle and the heater.
        List<String> ids = new ArrayList<>();
        ids.add("kitchen-kettle");
        Schedule morning = new Schedule("Morgon", ids);
        ids.add("bedroom-heater");
        Schedule evening = new Schedule("Kväll", ids);
        System.out.println("Morgonschemat: " + morning.plugIds());
        System.out.println("Kvällsschemat: " + evening.plugIds());

        // 3. Used equally often?
        UsageReport report = new UsageReport();
        for (int i = 0; i < 200; i++) {
            report.record("kitchen-kettle");
            report.record("bedroom-heater");
        }
        System.out.println("Lika använda? "
                + report.sameUsage("kitchen-kettle", "bedroom-heater"));

        // 4 and 5. Remove unused plugs
        report.addPlug(new SmartPlug("hall-charger", "Hall"));
        report.addPlug(kettle);
        report.addPlug(new SmartPlug("garage-charger", "Garage"));
        report.removeUnused();
        System.out.println("Kvar: " + report.getPlugs().size());
    }
}
