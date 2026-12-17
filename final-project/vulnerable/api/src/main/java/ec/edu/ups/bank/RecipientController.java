package ec.edu.ups.bank;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Searches the person who will receive a transfer. */
@RestController
public class RecipientController {

    private final JdbcClient jdbc;

    public RecipientController(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    // FLAW: exposes private data of other people (CWE-201, CWE-359)
    @GetMapping("/api/recipients")
    public List<Map<String, Object>> search(@RequestParam String q) {
        return jdbc.sql("""
                SELECT id, owner, number, national_id, balance FROM account
                WHERE owner LIKE '%' || :q || '%' OR national_id = :q OR number = :q ORDER BY id""")
                .param("q", q)
                .query()
                .listOfRows();
    }
}
