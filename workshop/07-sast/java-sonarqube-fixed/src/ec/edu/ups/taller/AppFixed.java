package ec.edu.ups.taller; // S1220: ya no se usa el paquete por defecto

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Base64;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Versión corregida de App.java siguiendo los 10 hallazgos de SonarQube.
 * La columna users.password guarda "sal:hash" (Base64), generado con {@link #hash}.
 */
public class AppFixed {

    private static final Logger LOG = Logger.getLogger(AppFixed.class.getName()); // S106

    private static final String DB_URL = "jdbc:sqlite:users.db";

    // S1068: se eliminó ADMIN_PASSWORD (campo sin uso y credencial escrita en el código)

    // S2245: generador criptográficamente seguro
    private static final SecureRandom RANDOM = new SecureRandom();

    private static final int SALT_BYTES = 16;
    private static final int ITERATIONS = 600_000;
    private static final int KEY_BITS = 256;

    public static void main(String[] args) throws SQLException, HashException {
        if (args.length == 3 && "--register".equals(args[0])) {
            register(args[1], args[2]);
            LOG.info("Usuario registrado");
            return;
        }

        String user = args.length > 0 ? args[0] : "guest";
        String pass = args.length > 1 ? args[1] : "";

        if (login(user, pass)) {
            LOG.log(Level.INFO, "Bienvenido {0}", user); // S2629: sin concatenar
            createToken(); // el token se entrega al cliente, no se escribe en el log (CWE-532)
            LOG.info("Token de sesión generado");
        } else {
            LOG.warning("Acceso denegado");
        }
    }

    // Alta de usuario: guarda "sal:hash" en lugar de la contraseña (usa hash())
    static void register(String user, String pass) throws SQLException, HashException {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        try (Connection c = DriverManager.getConnection(DB_URL);
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, user);
            ps.setString(2, hash(pass));
            ps.executeUpdate();
        }
    }

    // S2077: consulta parametrizada y recursos cerrados con try-with-resources
    static boolean login(String user, String pass) throws SQLException, HashException {
        String sql = "SELECT password FROM users WHERE username = ?";
        try (Connection c = DriverManager.getConnection(DB_URL);
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, user);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && verify(pass, rs.getString(1));
            }
        }
    }

    // S4790: PBKDF2-HMAC-SHA256 con sal aleatoria en lugar de MD5
    static String hash(String input) throws HashException {
        byte[] salt = new byte[SALT_BYTES];
        RANDOM.nextBytes(salt);
        byte[] derived = derive(input, salt);
        return Base64.getEncoder().encodeToString(salt) + ":" + Base64.getEncoder().encodeToString(derived);
    }

    static boolean verify(String input, String stored) throws HashException {
        String[] parts = stored.split(":");
        if (parts.length != 2) {
            return false;
        }
        byte[] salt = Base64.getDecoder().decode(parts[0]);
        byte[] expected = Base64.getDecoder().decode(parts[1]);
        // comparación en tiempo constante
        return MessageDigest.isEqual(expected, derive(input, salt));
    }

    private static byte[] derive(String input, byte[] salt) throws HashException {
        PBEKeySpec spec = new PBEKeySpec(input.toCharArray(), salt, ITERATIONS, KEY_BITS);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) { // S112: excepciones específicas
            throw new HashException("No se pudo calcular el hash", e);
        } finally {
            spec.clearPassword();
        }
    }

    static String createToken() {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    /** Excepción propia en lugar de lanzar Exception genérica (S112). */
    static class HashException extends Exception {
        private static final long serialVersionUID = 1L;

        HashException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
