package ax.ha.pp1.smarthome.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Counts how many times each plug has been used. */
public class UsageReport {
    private final Map<String, Integer> counts = new HashMap<>();
    private final List plugs = new ArrayList();

    public void addPlug(SmartPlug plug) {
        plugs.add(plug);
    }

    public List getPlugs() {
        return plugs;
    }

    /** Records that the plug with the given id has been used once. */
    public void record(String plugId) {
        counts.put(plugId, counts.getOrDefault(plugId, 0) + 1);
    }

    public int count(String plugId) {
        return counts.getOrDefault(plugId, 0);
    }

    /** True if two plugs have been used the same number of times. */
    public boolean sameUsage(String a, String b) {
        return counts.get(a) == counts.get(b);
    }

    /** Removes the plugs that have never been used. */
    public void removeUnused() {
        for (Object o : plugs) {
            SmartPlug plug = (SmartPlug) o;
            if (count(plug.getId()) == 0) {
                plugs.remove(plug);
            }
        }
    }
}
