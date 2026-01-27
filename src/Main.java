import java.util.Scanner;
import java.util.UUID;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // ===== MICRO:BIT =====
    static final String MICROBIT_COM_PORT = "COM3";
    static MicrobitReader microbit = new MicrobitReader();

    // Security maatregel opgenomen
    static int loginPogingen = 0;
    static long blokkadeTot = 0;

    // Meldingen
    static boolean meldingenToegestaan = false;

    public static void main(String[] args) {

        // Micro:bit verbinden bij start programma
        microbit.start(MICROBIT_COM_PORT);

        System.out.println("================================");
        System.out.println("        WELKOM BIJ ZOARZ         ");
        System.out.println("================================");

        boolean actief = true;

        while (actief) {
            System.out.println("1. Registreren");
            System.out.println("2. Inloggen");
            System.out.println("3. Wachtwoord vergeten");
            System.out.println("4. Afsluiten");
            System.out.print("Maak een keuze: ");

            int keuze = scanner.nextInt();
            scanner.nextLine();
            System.out.println();

            switch (keuze) {
                case 1 -> registreren();
                case 2 -> {
                    if (inloggen()) {
                        vraagMeldingen();
                        hoofdmenu();
                    }
                }
                case 3 -> wachtwoordVergeten();
                case 4 -> {
                    actief = false;
                    microbit.stop();
                    System.out.println("Programma afgesloten.");
                }
                default -> System.out.println("Ongeldige keuze.");
            }
        }
    }

    // REGISTRATIE
    static void registreren() {
        System.out.println(" === REGISTREREN === ");

        System.out.print("Voer voornaam in: ");
        String voornaam = scanner.nextLine();

        System.out.print("Voer achternaam in: ");
        String achternaam = scanner.nextLine();

        System.out.print("Voer adres in: ");
        String adres = scanner.nextLine();

        System.out.print("Voer postcode in: ");
        String postcode = scanner.nextLine();

        System.out.print("Voer e-mailadres in: ");
        String email = scanner.nextLine();

        System.out.print("Kies een gebruikersnaam: ");
        String gebruikersnaam = scanner.nextLine();

        System.out.print("Kies een wachtwoord: ");
        String wachtwoord = scanner.nextLine();
        String gehashtWachtwoord = hashWachtwoord(wachtwoord);

        String klantcode = UUID.randomUUID().toString().substring(0, 8);

        try {
            database.registreerGebruiker(
                    klantcode, voornaam, achternaam,
                    adres, postcode, email,
                    gebruikersnaam, gehashtWachtwoord
            );
            System.out.println("Account succesvol aangemaakt!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // INLOGGEN
    static boolean inloggen() {

        long huidigeTijd = System.currentTimeMillis();

        if (huidigeTijd < blokkadeTot) {
            long resterend = (blokkadeTot - huidigeTijd) / 1000;
            System.out.println("Account tijdelijk geblokkeerd. Wacht " + resterend + " seconden.");
            return false;
        }

        System.out.println(" === INLOGGEN === ");

        System.out.print("Gebruikersnaam: ");
        String gebruikersnaam = scanner.nextLine();

        System.out.print("Wachtwoord: ");
        String wachtwoord = scanner.nextLine();
        String gehashtWachtwoord = hashWachtwoord(wachtwoord);

        try {
            String voornaam = database.login(gebruikersnaam, gehashtWachtwoord);

            if (voornaam != null) {
                loginPogingen = 0;
                System.out.println("Welkom " + voornaam);
                return true;
            } else {
                loginPogingen++;
                System.out.println("Onjuiste gegevens. Poging " + loginPogingen + " van 3.");
                if (loginPogingen >= 3) {
                    blokkadeTot = System.currentTimeMillis() + (5 * 60 * 1000);
                }
                return false;
            }
        } catch (Exception e) {
            return false;
        }
    }

    // WACHTWOORD VERGETEN
    static void wachtwoordVergeten() {
        System.out.print("Voer uw e-mailadres in: ");
        String email = scanner.nextLine();
        try {
            if (database.emailBestaat(email)) {
                System.out.println("Herstelmail verzonden.");
            } else {
                System.out.println("E-mailadres niet gevonden.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // MELDINGEN
    static void vraagMeldingen() {
        System.out.println("Wilt u meldingen toestaan?");
        System.out.println("1. Ja");
        System.out.println("2. Nee");
        System.out.print("Maak een keuze: ");
        int keuze = scanner.nextInt();
        scanner.nextLine();
        meldingenToegestaan = (keuze == 1);
    }

    // ===== HOOFDMENU =====
    static void hoofdmenu() {
        boolean ingelogd = true;

        while (ingelogd) {
            System.out.println("=== HOOFDMENU ===");
            System.out.println("1. Bekijk koelkast");
            System.out.println("2. Instellingen");
            System.out.println("3. Uitloggen");
            System.out.print("Maak een keuze: ");
            int keuze = scanner.nextInt();
            scanner.nextLine();

            switch (keuze) {
                case 1 -> koelkastMenu();
                case 2 -> instellingenMenu();
                case 3 -> ingelogd = false;
            }
        }
    }

    static void instellingenMenu() {
        System.out.println("Meldingen aan/uit");
        meldingenToegestaan = !meldingenToegestaan;
    }

    static void koelkastMenu() {
        System.out.println("1. Groente");
        System.out.println("2. Fruit");
        System.out.println("3. Zuivel & Ei");
        System.out.println("4. Terug");
        System.out.print("Maak een keuze: ");

        int keuze = scanner.nextInt();
        scanner.nextLine();

        if (keuze != 4) {
            toonSensorData("Koelkast");
        }
    }

    // ===== LIVE SENSOR DATA =====
    static void toonSensorData(String categorie) {

        microbit.leesData();

        System.out.println("Categorie: " + categorie);

        Float temp = microbit.getTemperatuur();
        String deur = microbit.getDeurStatus();

        if (temp != null) {
            System.out.println("Temperatuur: " + temp + " °C");
        } else {
            System.out.println("Temperatuur: geen data");
        }

        System.out.println("Deurstatus: " + deur);

        if (meldingenToegestaan && "OPEN".equals(deur)) {
            System.out.println("⚠️ De koelkastdeur staat open!");
        }
    }

    // HASHEN
    static String hashWachtwoord(String wachtwoord) {
        try {
            var md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(wachtwoord.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException("Fout bij hashen");
        }
    }
}


