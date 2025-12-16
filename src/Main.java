import java.util.Scanner;

public class Main {

    // ====== Opgeslagen gegevens (tijdelijk, in geheugen) ======
    static String opgeslagenGebruiker = "";
    static String opgeslagenWachtwoord = "";
    static String opgeslagenEmail = "";
    static String opgeslagenAdres = "";

    static boolean meldingenToegestaan = false;

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean doorgaan = true;

        while (doorgaan) {

            System.out.println();
            System.out.println("================================");
            System.out.println("        WELKOM BIJ ZORZ          ");
            System.out.println("================================");
            System.out.println("1. Inloggen");
            System.out.println("2. Registreren");
            System.out.println("3. Wachtwoord vergeten");
            System.out.println("4. Afsluiten");
            System.out.print("Maak een keuze: ");

            int keuze = scanner.nextInt();
            // enter wegwerken
            scanner.nextLine();

            if (keuze == 1) {
                boolean gelukt = inloggen();

                if (gelukt) {
                    // Vraag meldingstoestemming
                    meldingenToegestaan = vraagMeldingen();

                    System.out.println("\nDruk op ENTER om naar het hoofdmenu te gaan...");
                    scanner.nextLine();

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
                doorgaan = false;
                System.out.println("Programma afgesloten.");
            }
            else {
                System.out.println("Ongeldige keuze.");
            }
        }

        scanner.close();
    }

    // ================= REGISTREREN =================
    public static void registreren() {

        System.out.println("\n=== Account registreren ===");

        System.out.print("Voer voornaam in: ");
        scanner.nextLine(); // alleen voor realisme, niet opgeslagen

        System.out.print("Voer achternaam in: ");
        scanner.nextLine();

        System.out.print("Voer gebruikersnaam in: ");
        opgeslagenGebruiker = scanner.nextLine();

        System.out.print("Voer wachtwoord in: ");
        opgeslagenWachtwoord = scanner.nextLine();

        System.out.print("Voer e-mailadres in: ");
        opgeslagenEmail = scanner.nextLine();

        System.out.print("Voer adres in: ");
        opgeslagenAdres = scanner.nextLine();

        System.out.println("Account succesvol aangemaakt!");
    }

    // ================= INLOGGEN =================
    public static boolean inloggen() {

        if (opgeslagenGebruiker.equals("")) {
            System.out.println("Er is nog geen account. Registreer eerst.");
            return false;
        }

        System.out.println("\n=== Inloggen ===");

        System.out.print("Gebruikersnaam: ");
        String gebruiker = scanner.nextLine();

        System.out.print("Wachtwoord: ");
        String wachtwoord = scanner.nextLine();

        if (gebruiker.equals(opgeslagenGebruiker)
                && wachtwoord.equals(opgeslagenWachtwoord)) {

            System.out.println("Inloggen succesvol. Welkom " + gebruiker + "!");
            return true;

        } else {
            System.out.println("Onjuiste gebruikersnaam of wachtwoord.");
            return false;
        }
    }

    // ================= WACHTWOORD VERGETEN =================
    public static void wachtwoordVergeten() {

        if (opgeslagenEmail.equals("")) {
            System.out.println("Er bestaat nog geen account.");
            return;
        }

        System.out.println("\n=== Wachtwoord vergeten ===");
        System.out.println("Er is een herstelmail gestuurd naar:");
        System.out.println(opgeslagenEmail);
    }

    // ================= MELDINGEN =================
    public static boolean vraagMeldingen() {

        System.out.println();
        System.out.println("=================================");
        System.out.println("ZORZ wil meldingen sturen");
        System.out.println("---------------------------------");
        System.out.println("Meldingen kunnen waarschuwingen");
        System.out.println("en updates bevatten.");
        System.out.println();
        System.out.println("1. Toestaan");
        System.out.println("2. Niet toestaan");
        System.out.print("Maak uw keuze: ");

        int keuze = scanner.nextInt();
        scanner.nextLine();

        if (keuze == 1) {
            System.out.println("Meldingen zijn ingeschakeld.");
            return true;
        } else {
            System.out.println("Meldingen zijn uitgeschakeld.");
            return false;
        }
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
                System.out.println("Koelkast is momenteel leeg.");

                if (meldingenToegestaan) {
                    System.out.println("🔔 Let op: sommige producten zijn bijna op!");
                }
            }
            else if (keuze == 2) {
                System.out.println("Instellingen komen later.");
            }
            else if (keuze == 3) {
                System.out.println("Uitgelogd.");
                ingelogd = false;
            }
            else {
                System.out.println("Ongeldige keuze.");
            }
        }
    }
}






