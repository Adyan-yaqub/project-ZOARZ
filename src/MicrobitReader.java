import com.fazecast.jSerialComm.SerialPort;

import java.io.InputStream;
import java.util.Scanner;

public class MicrobitReader {

    private SerialPort serialPort;
    private Scanner scanner;

    // Laatste gemeten waarden
    private Float temperatuur = null;
    private String deurStatus = "ONBEKEND";

    public boolean start(String portNaam) {
        serialPort = SerialPort.getCommPort(portNaam);
        serialPort.setBaudRate(9600);
        serialPort.setComPortTimeouts(SerialPort.TIMEOUT_SCANNER, 0, 0);

        if (!serialPort.openPort()) {
            System.out.println("❌ Kan poort niet openen: " + portNaam);
            return false;
        }

        InputStream in = serialPort.getInputStream();
        scanner = new Scanner(in);

        System.out.println("✅ Verbonden met micro:bit op " + portNaam);
        return true;
    }

    public void leesData() {
        if (scanner == null) return;

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            // TEMP:23.5
            if (line.startsWith("TEMP:")) {
                try {
                    temperatuur = Float.parseFloat(line.substring(5));
                } catch (NumberFormatException ignored) {}
            }

            // DOOR:OPEN / DOOR:CLOSED
            if (line.startsWith("DOOR:")) {
                deurStatus = line.substring(5);
            }
        }
    }

    public Float getTemperatuur() {
        return temperatuur;
    }

    public String getDeurStatus() {
        return deurStatus;
    }

    public void stop() {
        if (serialPort != null && serialPort.isOpen()) {
            serialPort.closePort();
            System.out.println(" Verbinding gesloten");
        }
    }
}
