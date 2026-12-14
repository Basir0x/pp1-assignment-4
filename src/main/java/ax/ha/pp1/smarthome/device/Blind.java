package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.Openable;
import ax.ha.pp1.smarthome.event.EventType;

/**
 * En smart persienn som kan öppnas stegvis från 0 (stängd) till 100 procent (helt öppen).
 *
 * <p>Persiennen lades till utan att någon befintlig klass ändrades: den ärver {@link Device},
 * realiserar {@link Openable} och kan därför användas av vilken åtgärd som helst som frågar efter
 * förmågan.
 */
public class Blind extends Device implements Openable {

    private int opening;

    public Blind(String id, String name, String room) {
        super(id, name, room);
    }

    @Override
    public void open(int percent) {
        int value = Percent.check(percent, "Öppningen");
        if (value != opening) {
            opening = value;
            record(EventType.OPENING_SET);
        }
    }

    @Override
    public int getOpening() {
        return opening;
    }

    @Override
    protected String state() {
        return opening + " % öppen";
    }
}
