package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.TemperatureAdjustable;
import ax.ha.pp1.smarthome.event.EventType;

/**
 * En termostat. Den kan varken tändas eller låsas – den har bara sin temperatur.
 */
public class Thermostat extends Device implements TemperatureAdjustable {

    private int targetTemperature;

    /**
     * @throws IllegalArgumentException om temperaturen ligger utanför 5–30 grader
     */
    public Thermostat(String id, String name, String room, int targetTemperature) {
        super(id, name, room);
        this.targetTemperature = requireTemperature(targetTemperature);
    }

    @Override
    public void setTargetTemperature(int celsius) {
        int value = requireTemperature(celsius);
        if (value != targetTemperature) {
            targetTemperature = value;
            record(EventType.TEMPERATURE_SET);
        }
    }

    @Override
    public int getTargetTemperature() {
        return targetTemperature;
    }

    @Override
    protected String state() {
        return targetTemperature + " °C";
    }

    private static int requireTemperature(int celsius) {
        if (celsius < 5 || celsius > 30) {
            throw new IllegalArgumentException("Temperaturen måste vara 5-30 grader, inte " + celsius);
        }
        return celsius;
    }
}
