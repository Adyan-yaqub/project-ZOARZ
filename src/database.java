import java.sql.*;

public class database {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/zoarz";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Keukenrol1!";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public static void registreerGebruiker(
            String klantcode, String voornaam, String achternaam,
            String adres, String postcode, String email,
            String gebruikersnaam, String wachtwoord
    ) throws SQLException {

        String sql = """
            INSERT INTO klant
            (klantcode, voornaam, achternaam, adres, postcode, emailadres, gebruikersnaam, wachtwoord)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, klantcode);
            ps.setString(2, voornaam);
            ps.setString(3, achternaam);
            ps.setString(4, adres);
            ps.setString(5, postcode);
            ps.setString(6, email);
            ps.setString(7, gebruikersnaam);
            ps.setString(8, wachtwoord);

            ps.executeUpdate();
        }
    }

    public static String login(String gebruikersnaam, String wachtwoord) throws SQLException {

        String sql = "SELECT voornaam FROM klant WHERE gebruikersnaam = ? AND wachtwoord = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, gebruikersnaam);
            ps.setString(2, wachtwoord);

            ResultSet rs = ps.executeQuery();
            return rs.next() ? rs.getString("voornaam") : null;
        }
    }

    public static boolean emailBestaat(String email) throws SQLException {

        String sql = "SELECT 1 FROM klant WHERE emailadres = ?";

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            return ps.executeQuery().next();
        }
    }
}


