package ax.ha.pp1.smarthome;

import ax.ha.pp1.smarthome.device.Blind;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.device.DimmableLamp;
import ax.ha.pp1.smarthome.device.DoorLock;
import ax.ha.pp1.smarthome.device.Lamp;
import ax.ha.pp1.smarthome.device.MotionSensor;
import ax.ha.pp1.smarthome.device.Thermostat;
import ax.ha.pp1.smarthome.device.WallSocket;
import ax.ha.pp1.smarthome.event.DeviceEvent;
import ax.ha.pp1.smarthome.home.Home;
import ax.ha.pp1.smarthome.scene.ActivateMotion;
import ax.ha.pp1.smarthome.scene.DimTo;
import ax.ha.pp1.smarthome.scene.LockAll;
import ax.ha.pp1.smarthome.scene.OpenAll;
import ax.ha.pp1.smarthome.scene.Scene;
import ax.ha.pp1.smarthome.scene.SetTemperature;
import ax.ha.pp1.smarthome.scene.SwitchOff;
import ax.ha.pp1.smarthome.scene.SwitchOn;

import java.util.List;

/**
 * Visar att smarta hemmet fungerar: bygger ett hem med tio enheter, skriver ut enheterna rum för
 * rum, kör scenarierna och skriver ut de fem senaste händelserna i loggen.
 */
public class Main {

    private static final List<String> ROOMS = List.of("Hall", "Vardagsrum", "Sovrum", "Kök");

    public static void main(String[] args) {
        Home home = buildHome();

        System.out.println("Hemmet hos familjen Lindqvist");
        printHome(home);
        printLowBattery(home);

        run(home, filmkval());
        run(home, morgon());
        run(home, godnatt());
        printLatestEvents(home, 5);
    }

    /** Ett hem med de tio enheterna, med samma id som i hemcentralens fil. */
    private static Home buildHome() {
        Home home = new Home();

        Lamp hallCeiling = new Lamp("hall-ceiling", "Taklampa", "Hall");
        hallCeiling.turnOn();
        home.addDevice(hallCeiling);
        home.addDevice(new DoorLock("hall-door", "Ytterdörr", "Hall", 55));
        home.addDevice(new MotionSensor("hall-motion", "Rörelsesensor", "Hall", 12));

        DimmableLamp livingCeiling = new DimmableLamp("living-ceiling", "Taklampa", "Vardagsrum");
        livingCeiling.setBrightness(100);
        home.addDevice(livingCeiling);
        DimmableLamp livingFloor = new DimmableLamp("living-floor", "Golvlampa", "Vardagsrum");
        livingFloor.setBrightness(60);
        home.addDevice(livingFloor);
        home.addDevice(new Thermostat("living-thermostat", "Termostat", "Vardagsrum", 21));
        home.addDevice(new Blind("living-blind", "Persienn", "Vardagsrum"));

        Lamp kitchenCeiling = new Lamp("kitchen-ceiling", "Taklampa", "Kök");
        kitchenCeiling.turnOn();
        home.addDevice(kitchenCeiling);
        WallSocket kitchenCoffee = new WallSocket("kitchen-coffee", "Kaffebryggare", "Kök");
        kitchenCoffee.turnOn();
        home.addDevice(kitchenCoffee);

        home.addDevice(new Thermostat("bedroom-thermostat", "Termostat", "Sovrum", 21));

        return home;
    }

    /** Dimmar lamporna i vardagsrummet till 20 procent och släcker i köket. */
    private static Scene filmkval() {
        Scene scene = new Scene("Filmkväll");
        scene.addAction(new DimTo(20, "Vardagsrum"));
        scene.addAction(new SwitchOff("Kök"));
        return scene;
    }

    /** Släcker allt, låser alla dörrar, sänker värmen till 18 grader och aktiverar sensorn. */
    private static Scene godnatt() {
        Scene scene = new Scene("Godnatt");
        scene.addAction(new SwitchOff(null));
        scene.addAction(new SetTemperature(18, null));
        scene.addAction(new LockAll(null));
        scene.addAction(new ActivateMotion(null));
        return scene;
    }

    /** Öppnar alla persienner och tänder i köket. */
    private static Scene morgon() {
        Scene scene = new Scene("Morgon");
        scene.addAction(new OpenAll(100, null));
        scene.addAction(new SwitchOn("Kök"));
        return scene;
    }

    private static void run(Home home, Scene scene) {
        System.out.println("Kör " + scene.getName());
        int affected = scene.run(home);
        System.out.println("  " + scene.getName() + " påverkade " + affected + " enheter.");
        printHome(home);
    }

    private static void printLatestEvents(Home home, int n) {
        System.out.println();
        System.out.println("De " + n + " senaste händelserna:");
        for (DeviceEvent event : home.log().latest(n)) {
            Device device = home.findById(event.deviceId());
            System.out.println("  " + device.getName() + " (" + event.deviceId() + ") "
                    + event.type().label());
        }
    }

    private static void printHome(Home home) {
        for (String room : ROOMS) {
            System.out.println();
            System.out.println(room);
            for (Device device : home.devicesInRoom(room)) {
                System.out.println("  " + device.describe());
            }
        }
        System.out.println();
    }

    private static void printLowBattery(Home home) {
        System.out.println("Behöver nya batterier (under " + Home.LOW_BATTERY_PERCENT + " %):");
        List<Device> low = home.lowBatteryDevices();
        if (low.isEmpty()) {
            System.out.println("  inga");
        }
        for (Device device : low) {
            System.out.println("  " + device.describe());
        }
        System.out.println();
    }
}
