import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Scanner;

public class Main {

    // ================= DATABASE CLASS =================
    public static class MySqlDatabase {
        public static final String URL = "jdbc:mysql://localhost:3306/zoarz";
        public static final String USER = "root";
        public static final String PASSWORD = "Keukenrol1!";
    }

    // ================= ACCOUNTGEGEVENS =================
    static String opgeslagenGebruiker = "";
    static String opgeslagenWachtwoord = "";
    static String opgeslagenEmail = "";
    static String opgeslagenAdres = "";

    static boolean meldingenToegestaan = false;
    static int loginPogingen = 0;

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Connection con = null;
        Statement stat = null;

        try {
            con = DriverManager.getConnection(
                    MySqlDatabase.URL,
                    MySqlDatabase.USER,
                    MySqlDatabase.PASSWORD
            );
            System.out.println("Connectie met database succesvol!");
            stat = con.createStatement();

        } catch (Exception e) {
            System.out.println("Database connectie mislukt:");
            e.printStackTrace();
        } finally {
            try {
                if (stat != null) {
                    stat.close();
                }
                if (con != null) {
                    con.close();
                }
            } catch (Exception e) {
                System.out.println("Fout bij sluiten van database.");
            }
        }

        boolean programmaActief = true;

        while (programmaActief) {

            System.out.println();
            System.out.println("================================");
            System.out.println("        WELKOM BIJ ZOARZ         ");
            System.out.println("================================");
            System.out.println("1. Inloggen");
            System.out.println("2. Registreren");
            System.out.println("3. Wachtwoord vergeten");
            System.out.println("4. Afsluiten");
            System.out.print("Maak een keuze: ");

            int keuze = scanner.nextInt();
            scanner.nextLine();

            if (keuze == 1) {
                boolean gelukt = inloggen();
                if (gelukt) {
                    meldingenToegestaan = vraagMeldingen();
                    hoofdmenu();
                }
            }
            else if (keuze == 2) {
                registreren();
            }
            else if (keuze == 3) {
                wachtwoordVergeten();
            }
            else if (keuze == 4) {
                programmaActief = false;
                System.out.println("Programma afgesloten.");
            }
            else {
                System.out.println("Ongeldige keuze, probeer opnieuw.");
            }
        }

        scanner.close();
    }

    // ================= REGISTREREN =================
    public static void registreren() {

        System.out.println("\n=== Account aanmaken ===");

        System.out.print("Voer uw voornaam in: ");
        scanner.nextLine();

        System.out.print("Voer uw achternaam in: ");
        scanner.nextLine();

        System.out.print("Kies een gebruikersnaam: ");
        opgeslagenGebruiker = scanner.nextLine();

        boolean geldigWachtwoord = false;
        while (!geldigWachtwoord) {
            System.out.print("Kies een wachtwoord (minimaal 6 tekens): ");
            opgeslagenWachtwoord = scanner.nextLine();

            if (opgeslagenWachtwoord.length() >= 6) {
                geldigWachtwoord = true;
            } else {
                System.out.println("Wachtwoord is te kort.");
            }
        }

        System.out.print("Voer uw e-mailadres in: ");
        opgeslagenEmail = scanner.nextLine();

        System.out.print("Voer uw adres in: ");
        opgeslagenAdres = scanner.nextLine();

        System.out.println("Account succesvol aangemaakt!");
    }

    // ================= INLOGGEN =================
    public static boolean inloggen() {

        if (opgeslagenGebruiker.equals("")) {
            System.out.println("Er bestaat nog geen account.");
            return false;
        }

        if (loginPogingen >= 3) {
            System.out.println("Te veel mislukte pogingen.");
            return false;
        }

        System.out.println("\n=== Inloggen ===");

        System.out.print("Gebruikersnaam: ");
        String gebruiker = scanner.nextLine();

        System.out.print("Wachtwoord: ");
        String wachtwoord = scanner.nextLine();

        if (gebruiker.equals(opgeslagenGebruiker)
                && wachtwoord.equals(opgeslagenWachtwoord)) {

            loginPogingen = 0;
            System.out.println("Inloggen gelukt. Welkom " + gebruiker + "!");
            return true;
        } else {
            loginPogingen++;
            System.out.println("Onjuist. Poging " + loginPogingen + " van 3.");
            return false;
        }
    }

    // ================= WACHTWOORD VERGETEN =================
    public static void wachtwoordVergeten() {

        if (opgeslagenEmail.equals("")) {
            System.out.println("Er bestaat nog geen account.");
            return;
        }

        System.out.println("\nHerstelmail gestuurd naar:");
        System.out.println(opgeslagenEmail);
    }

    // ================= MELDINGEN =================
    public static boolean vraagMeldingen() {

        System.out.println("\nZOARZ wil meldingen sturen");
        System.out.println("1. Toestaan");
        System.out.println("2. Niet toestaan");
        System.out.print("Maak uw keuze: ");

        int keuze = scanner.nextInt();
        scanner.nextLine();

        return keuze == 1;
    }

    // ================= HOOFDMENU =================
    public static void hoofdmenu() {

        boolean ingelogd = true;

        while (ingelogd) {

            System.out.println("\n=== HOOFDMENU ===");
            System.out.println("1. Bekijk koelkast");
            System.out.println("2. Instellingen");
            System.out.println("3. Uitloggen");
            System.out.print("Maak een keuze: ");

            int keuze = scanner.nextInt();
            scanner.nextLine();

            if (keuze == 1) {
                System.out.println("De koelkast is momenteel leeg.");
                if (meldingenToegestaan) {
                    System.out.println("Let op: sommige producten zijn bijna op.");
                }
            }
            else if (keuze == 2) {
                System.out.println("Instellingen zijn nog niet beschikbaar.");
            }
            else if (keuze == 3) {
                System.out.println("U bent uitgelogd.");
                ingelogd = false;
            }
            else {
                System.out.println("Ongeldige keuze.");
            }
        }
    }
}
