package ec.edu.ups.bank;

import java.math.BigDecimal;
import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
public class AccountController {

    private final JdbcClient jdbc;

    public AccountController(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/me")
    public Account me(Principal principal) {
        return findByOwner(principal.getName());
    }

    // FLAW: IDOR (CWE-639). Ownership of the account is never checked.
    @GetMapping("/accounts/{id}")
    public Account account(@PathVariable long id) {
        return findById(id);
    }

    @Transactional
    @PostMapping("/transfers")
    public Account transfer(@RequestParam long to, @RequestParam BigDecimal amount,
            @RequestParam(name = "from", required = false) Long fromId, Principal principal) {
        // FLAW: the source account sent by the client is used without checking its owner (CWE-639)
        Account from = fromId == null ? findByOwner(principal.getName()) : findById(fromId);
        // More than 2 decimals would be rounded by the database and create money
        if (amount.signum() <= 0 || amount.stripTrailingZeros().scale() > 2 || from.id() == to) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }
        int debited = jdbc.sql("UPDATE account SET balance = balance - :amount WHERE id = :id AND balance >= :amount")
                .param("amount", amount)
                .param("id", from.id())
                .update();
        if (debited == 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient funds");
        }
        int credited = jdbc.sql("UPDATE account SET balance = balance + :amount WHERE id = :id")
                .param("amount", amount)
                .param("id", to)
                .update();
        if (credited == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return findByOwner(principal.getName());
    }

    private Account findById(long id) {
        return jdbc.sql("SELECT id, owner, balance FROM account WHERE id = :id")
                .param("id", id)
                .query(Account.class)
                .optional()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private Account findByOwner(String owner) {
        return jdbc.sql("SELECT id, owner, balance FROM account WHERE owner = :owner")
                .param("owner", owner)
                .query(Account.class)
                .optional()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
