import java.sql.*;
import java.util.Scanner;
import java.util.UUID;

public class Main {


                       // Database configuratie
    static final String DB_URL = "jdbc:mysql://localhost:3306/zoarz";
    static final String DB_USER = "root";
    static final String DB_PASSWORD = "Keukenrol1!";

    static Scanner scanner = new Scanner(System.in);





               // Security maatregelen opgenomen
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

                                    //  REGISTREREN
    static void registreren() {

        System.out.println("\n=== REGISTREREN ===");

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



                                  // Interne klantcode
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

            System.out.println("\nAccount succesvol aangemaakt!");
            System.out.println("Log in met uw gebruikersnaam en wachtwoord.");

        } catch (SQLException e) {
            System.out.println("Fout bij registreren (gebruikersnaam bestaat mogelijk al). Probeer het opnieuw");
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

        System.out.println("\n=== INLOGGEN ===");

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
            System.out.println("Databasefout bij inloggen.");
            e.printStackTrace();
            return false;
        }
    }

    // WACHTWOORD VERGETEN
    static void wachtwoordVergeten() {

        System.out.println("\n=== WACHTWOORD VERGETEN ===");
        System.out.print("Voer uw e-mailadres in: ");
        String email = scanner.nextLine();

        String sql = "SELECT * FROM klant WHERE emailadres = ?";

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Herstelverzoek ontvangen.");
                System.out.println("Een herstelmail is gestuurd naar: " + email);
            } else {
                System.out.println("E-mailadres niet gevonden.");
            }

        } catch (SQLException e) {
            System.out.println("Fout bij wachtwoord vergeten.");
            e.printStackTrace();
        }
    }

    //  MELDINGEN
    static void vraagMeldingen() {

        System.out.println("\nWilt u meldingen toestaan?");
        System.out.println("1. Ja");
        System.out.println("2. Nee");
        System.out.print("Keuze: ");

        int keuze = scanner.nextInt();
        scanner.nextLine();

        meldingenToegestaan = (keuze == 1);

        if (meldingenToegestaan) {
            System.out.println("Meldingen ingeschakeld.");
        } else {
            System.out.println("Meldingen uitgeschakeld.");
        }
    }

    // HOOFDMENU
    static void hoofdmenu() {

        boolean ingelogd = true;

        while (ingelogd) {
            System.out.println("\n=== HOOFDMENU ===");
            System.out.println("1. Bekijk koelkast");
            System.out.println("2. Instellingen");
            System.out.println("3. Uitloggen");
            System.out.print("Keuze: ");

            int keuze = scanner.nextInt();
            scanner.nextLine();

            switch (keuze) {
                case 1 -> {
                    System.out.println("Koelkast is momenteel leeg.");
                    if (meldingenToegestaan) {
                        System.out.println("Melding: sommige producten zijn bijna op.");
                    }
                }
                case 2 -> System.out.println("Instellingen volgen later.");
                case 3 -> {
                    ingelogd = false;
                    System.out.println("U bent uitgelogd.");
                }
                default -> System.out.println("Ongeldige keuze.");
            }
        }
    }
    // Wachtwoord hashen (SHA-256)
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
