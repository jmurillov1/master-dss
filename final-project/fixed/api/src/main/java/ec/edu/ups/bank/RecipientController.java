package ec.edu.ups.bank;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** Searches the person who will receive a transfer. */
@RestController
public class RecipientController {

    /** FIX V12: only what is needed to send money. */
    public record Recipient(long id, String owner, String maskedNumber) {
    }

    private final JdbcClient jdbc;

    public RecipientController(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/api/recipients")
    public List<Recipient> search(@RequestParam String q) {
        // Short terms would list everyone
        if (q.length() < 3) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        return jdbc.sql("SELECT id, owner, number FROM account WHERE owner = :q OR national_id = :q OR number = :q")
                .param("q", q)
                .query((row, index) -> new Recipient(row.getLong("id"), row.getString("owner"),
                        "******" + row.getString("number").substring(6)))
                .list();
    }
}
