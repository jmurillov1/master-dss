package ec.edu.ups.bank;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Administration functions. FIX V8 and V9: the ADMIN role of the server session is
 * required in SecurityConfig; nothing sent by the client decides the role.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final JdbcClient jdbc;

    public AdminController(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/users")
    public List<Map<String, Object>> users() {
        return jdbc.sql("SELECT owner, number, national_id, balance FROM account ORDER BY id").query().listOfRows();
    }

    @GetMapping("/audit")
    public List<Map<String, Object>> audit() {
        return jdbc.sql("SELECT actor, detail FROM audit_event ORDER BY id").query().listOfRows();
    }
}
