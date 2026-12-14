package ax.ha.pp1.smarthome.review;

import java.util.List;

/** A schedule with a name and the plugs that are switched on according to the schedule. */
public record Schedule(String name, List<String> plugIds) {

    public Schedule {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Namnet saknas");
        }
        plugIds = List.copyOf(plugIds);
    }

    public int size() {
        return plugIds.size();
    }
}
