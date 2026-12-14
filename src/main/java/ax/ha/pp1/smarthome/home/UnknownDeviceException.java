package ax.ha.pp1.smarthome.home;

// Del D1. Kodskelett: ett unchecked undantag för ett id som inte finns i hemmet.
// Ditt hem kastar det. Signaturerna får inte ändras. Javadoc skriver du själv,
// med en motivering till varför undantaget är unchecked.
public class UnknownDeviceException extends IllegalArgumentException {

    public UnknownDeviceException(String deviceId) {
        // TODO del D: meddelandet ska bli "Okänd enhet: " följt av deviceId.
    }

    public String getDeviceId() {
        throw new UnsupportedOperationException("Inte implementerad än");
    }
}
