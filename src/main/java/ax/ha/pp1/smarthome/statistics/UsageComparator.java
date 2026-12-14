package ax.ha.pp1.smarthome.statistics;

import java.util.Comparator;
import java.util.Map;

/**
 * Sorterar enhets-id:n efter hur många händelser de har. Den mest använda först, och vid lika
 * antal i bokstavsordning.
 */
public class UsageComparator implements Comparator<String> {

    private final Map<String, Integer> counts;

    public UsageComparator(Map<String, Integer> counts) {
        this.counts = counts;
    }

    @Override
    public int compare(String a, String b) {
        int byCount = Integer.compare(counts.get(b), counts.get(a));
        if (byCount != 0) {
            return byCount;
        }
        return a.compareTo(b);
    }
}
