package ec.edu.ups.bank;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** Administration functions. */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final JdbcClient jdbc;

    public AdminController(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    // FLAW: forced browsing (CWE-862). Any logged-in user can call it.
    @GetMapping("/users")
    public List<Map<String, Object>> users() {
        return jdbc.sql("SELECT owner, number, national_id, balance FROM account ORDER BY id").query().listOfRows();
    }

    // FLAW: the role comes from a cookie the client can edit (CWE-863)
    @GetMapping("/audit")
    public List<Map<String, Object>> audit(@CookieValue(name = "role", defaultValue = "customer") String role) {
        if (!"admin".equals(role)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }
        return jdbc.sql("SELECT actor, detail FROM audit_event ORDER BY id").query().listOfRows();
    }
}
