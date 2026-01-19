import java.sql.*;
import java.util.Scanner;
import java.util.UUID;

public class Main {

    // Database configuratie
    static final String DB_URL = "jdbc:mysql://localhost:3306/zoarz";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "Keukenrol1!";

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

        String sql = """
            INSERT INTO klant
            (klantcode, voornaam, achternaam, adres, postcode, emailadres, gebruikersnaam, wachtwoord)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, klantcode);
            ps.setString(2, voornaam);
            ps.setString(3, achternaam);
            ps.setString(4, adres);
            ps.setString(5, postcode);
            ps.setString(6, email);
            ps.setString(7, gebruikersnaam);
            ps.setString(8, gehashtWachtwoord);

            ps.executeUpdate();

            System.out.println("Account succesvol aangemaakt!");
            System.out.println("Log in met uw gebruikersnaam en wachtwoord.");

        } catch (SQLException e) {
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

        String sql = "SELECT * FROM klant WHERE gebruikersnaam = ? AND wachtwoord = ?";

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, gebruikersnaam);
            ps.setString(2, gehashtWachtwoord);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                loginPogingen = 0;
                System.out.println("Inloggen gelukt.");
                System.out.println("Welkom " + rs.getString("voornaam"));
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

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // WACHTWOORD VERGETEN
    static void wachtwoordVergeten() {

        System.out.println(" === WACHTWOORD VERGETEN === ");
        System.out.print("Voer uw e-mailadres in: ");
        String email = scanner.nextLine();

        String sql = "SELECT * FROM klant WHERE emailadres = ?";

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Herstelverzoek ontvangen.");
                System.out.println("Een herstelmail is gestuurd.");
            } else {
                System.out.println("E-mailadres niet gevonden.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // MELDINGEN BIJ EERSTE LOGIN
    static void vraagMeldingen() {

        System.out.println("Wilt u meldingen toestaan?");
        System.out.println("1. Ja");
        System.out.println("2. Nee");
        System.out.print("Keuze: ");

        int keuze = scanner.nextInt();
        scanner.nextLine();

        meldingenToegestaan = (keuze == 1);
    }

    // HOOFDMENU
    static void hoofdmenu() {

        boolean ingelogd = true;

        while (ingelogd) {
            System.out.println("  === HOOFDMENU ===  ");
            System.out.println("1. Bekijk koelkast");
            System.out.println("2. Instellingen");
            System.out.println("3. Uitloggen");
            System.out.print("Keuze: ");

            int keuze = scanner.nextInt();
            scanner.nextLine();

            switch (keuze) {
                case 1 -> koelkastMenu();
                case 2 -> instellingenMenu();
                case 3 -> ingelogd = false;
                default -> System.out.println("Ongeldige keuze.");
            }
        }
    }

    // INSTELLINGEN MENU
    static void instellingenMenu() {

        boolean actief = true;

        while (actief) {
            System.out.println("  === INSTELLINGEN ===  ");
            System.out.println("1. Meldingen inschakelen");
            System.out.println("2. Meldingen uitschakelen");
            System.out.println("3. Terug");
            System.out.print("Keuze: ");

            int keuze = scanner.nextInt();
            scanner.nextLine();

            switch (keuze) {
                case 1 -> {
                    meldingenToegestaan = true;
                    System.out.println("Meldingen zijn ingeschakeld.");
                }
                case 2 -> {
                    meldingenToegestaan = false;
                    System.out.println("Meldingen zijn uitgeschakeld.");
                }
                case 3 -> actief = false;
                default -> System.out.println("Ongeldige keuze.");
            }
        }
    }

    // KOELKAST MENU
    static void koelkastMenu() {

        boolean actief = true;

        while (actief) {
            System.out.println("  === KOELKAST CATEGORIEËN ===  ");
            System.out.println("1. Groente");
            System.out.println("2. Fruit");
            System.out.println("3. Zuivel & Ei");
            System.out.println("4. Dranken");
            System.out.println("5. Vlees & Vis");
            System.out.println("6. Terug");

            int keuze = scanner.nextInt();
            scanner.nextLine();

            switch (keuze) {
                case 1 -> toonSensorData("Groente");
                case 2 -> toonSensorData("Fruit");
                case 3 -> toonSensorData("Zuivel & Ei");
                case 4 -> toonSensorData("Dranken");
                case 5 -> toonSensorData("Vlees & Vis");
                case 6 -> actief = false;
                default -> System.out.println("Ongeldige keuze.");
            }
        }
    }

    // PLACEHOLDER SENSOR DATA
    static void toonSensorData(String categorie) {

        System.out.println("Categorie: " + categorie);
        System.out.println("Temperatuur: live meting via micro:bit");
        System.out.println("Luchtvochtigheid: live meting via micro:bit");
        System.out.println("Lichtniveau: live meting via micro:bit");

        if (meldingenToegestaan) {
            System.out.println("Melding actief voor deze categorie.");
        }
    }

    // HASHEN
    static String hashWachtwoord(String wachtwoord) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(wachtwoord.getBytes());

            StringBuilder resultaat = new StringBuilder();
            for (byte b : bytes) {
                resultaat.append(String.format("%02x", b));
            }
            return resultaat.toString();

        } catch (Exception e) {
            throw new RuntimeException("Fout bij hashen");
        }
    }
}

