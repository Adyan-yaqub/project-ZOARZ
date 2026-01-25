import java.util.Scanner;
import java.util.UUID;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    // Security maatregel opgenomen
    static int loginPogingen = 0;
    static long blokkadeTot = 0;

    // Meldingen
    static boolean meldingenToegestaan = false;

    public static void main(String[] args) {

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
                    System.out.println("Programma afgesloten.");
                }
                default -> System.out.println("Ongeldige keuze.");
            }
        }
    }

    // REGISTREREN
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
            System.out.println("Log in met uw gebruikersnaam en wachtwoord.");

        } catch (Exception e) {
            System.out.println("Fout bij registreren.");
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
                System.out.println("Inloggen gelukt.");
                System.out.println("Welkom " + voornaam);
                return true;
            } else {
                loginPogingen++;
                System.out.println("Onjuiste gegevens. Poging " + loginPogingen + " van 3.");

                if (loginPogingen >= 3) {
                    blokkadeTot = System.currentTimeMillis() + (5 * 60 * 1000);
                    System.out.println("Te veel pogingen. Account 5 minuten geblokkeerd.");
                }
                return false;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // WACHTWOORD VERGETEN
    static void wachtwoordVergeten() {

        System.out.println(" === WACHTWOORD VERGETEN === ");
        System.out.print("Voer uw e-mailadres in: ");
        String email = scanner.nextLine();

        try {
            if (database.emailBestaat(email)) {
                System.out.println("Herstelverzoek ontvangen.");
                System.out.println("Een herstelmail is gestuurd.");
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
        System.out.println("Maak een keuze: ");

        int keuze = scanner.nextInt();
        if (keuze == 1){
            System.out.println("Meldingen ingeschakeld.");
        }

        scanner.nextLine();
        meldingenToegestaan = (keuze == 1);
    }

    // HOOFDMENU (ONGEWIJZIGD)
    static void hoofdmenu() { /* exact zoals jij had */ }

    static void instellingenMenu() { /* exact zoals jij had */ }

    static void koelkastMenu() { /* exact zoals jij had */ }

    static void toonSensorData(String categorie) { /* exact zoals jij had */ }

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


