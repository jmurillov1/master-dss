import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Random;

public class App {
    private static final String DB_URL = "jdbc:sqlite:users.db";

    // Credencial escrita en el código fuente
    private static final String ADMIN_PASSWORD = "Admin#2026";

    // Generador no criptográfico usado para un token de sesión
    private static final Random random = new Random();

    public static void main(String[] args) throws Exception {
        String user = args.length > 0 ? args[0] : "guest";
        String pass = args.length > 1 ? args[1] : "";

        if (login(user, pass)) {
            System.out.println("Bienvenido " + user);
            System.out.println("Token de sesión: " + createToken());
        } else {
            System.out.println("Acceso denegado");
        }
    }

    // Consulta SQL armada por concatenación con datos del usuario
    static boolean login(String user, String pass) throws Exception {
        Connection c = DriverManager.getConnection(DB_URL);
        Statement st = c.createStatement();
        ResultSet rs = st.executeQuery(
                "SELECT COUNT(*) FROM users WHERE username = '" + user
                        + "' AND password = '" + hash(pass) + "'");
        rs.next();
        return rs.getInt(1) > 0;
    }

    // Algoritmo de hash débil para contraseñas
    static String hash(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] digest = md.digest(input.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    static String createToken() {
        return Long.toHexString(random.nextLong());
    }
}