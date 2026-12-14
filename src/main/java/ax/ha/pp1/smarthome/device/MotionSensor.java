package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.BatteryPowered;
import ax.ha.pp1.smarthome.capability.MotionDetectable;
import ax.ha.pp1.smarthome.event.EventType;

/**
 * En rörelsesensor. Den registrerar bara rörelse när den är aktiverad, och den går på batteri.
 */
public class MotionSensor extends Device implements MotionDetectable, BatteryPowered {

    private boolean active;
    private final int batteryLevel;

    /**
     * @throws IllegalArgumentException om batterinivån ligger utanför 0–100
     */
    public MotionSensor(String id, String name, String room, int batteryLevel) {
        super(id, name, room);
        this.batteryLevel = Percent.check(batteryLevel, "Batterinivån");
    }

    @Override
    public void activate() {
        if (!active) {
            active = true;
            record(EventType.ARMED);
        }
    }

    @Override
    public void deactivate() {
        if (active) {
            active = false;
            record(EventType.DISARMED);
        }
    }

    @Override
    public boolean isActive() {
        return active;
    }

    @Override
    public boolean detectMotion() {
        if (!active) {
            return false;
        }
        record(EventType.MOTION);
        return true;
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    protected String state() {
        return (active ? "aktiverad" : "avaktiverad") + ", batteri " + batteryLevel + " %";
    }
}
