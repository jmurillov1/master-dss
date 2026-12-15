package ec.edu.ups.bank;

import java.math.BigDecimal;
import java.security.Principal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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

    private static final Logger LOG = LoggerFactory.getLogger(AccountController.class);

    private final JdbcClient jdbc;
    private final AccountAccessPolicy policy;

    public AccountController(JdbcClient jdbc, AccountAccessPolicy policy) {
        this.jdbc = jdbc;
        this.policy = policy;
    }

    @GetMapping("/me")
    public Account me(Principal principal) {
        return findByOwner(principal.getName());
    }

    @GetMapping("/accounts/{id}")
    public Account account(@PathVariable long id, Principal principal) {
        Account account = findById(id);
        // FIX V1: the account must belong to the session user
        policy.requireOwner(account, principal);
        return account;
    }

    @Transactional
    @PostMapping("/transfers")
    public Account transfer(@RequestParam long to, @RequestParam BigDecimal amount,
            @RequestParam(name = "from", required = false) Long fromId, Principal principal) {
        Account from = fromId == null ? findByOwner(principal.getName()) : findById(fromId);
        // FIX V7: the client may choose the source account, but only among its own
        policy.requireOwner(from, principal);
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
        LOG.info("TRANSFER user={} from={} to={} amount={}", principal.getName(), from.id(), to, amount);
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
