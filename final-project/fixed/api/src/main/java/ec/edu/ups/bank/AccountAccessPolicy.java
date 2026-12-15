package ec.edu.ups.bank;

import java.security.Principal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

/** Single place that decides who may use an account. */
@Component
public class AccountAccessPolicy {

    private static final Logger LOG = LoggerFactory.getLogger(AccountAccessPolicy.class);

    /** Answers 404, not 403, so account numbers cannot be enumerated. */
    public void requireOwner(Account account, Principal principal) {
        if (!account.owner().equals(principal.getName())) {
            LOG.warn("DENIED user={} account={}", principal.getName(), account.id());
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        LOG.info("ALLOWED user={} account={}", principal.getName(), account.id());
    }
}
