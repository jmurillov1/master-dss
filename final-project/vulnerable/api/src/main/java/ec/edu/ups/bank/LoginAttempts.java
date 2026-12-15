package ec.edu.ups.bank;

import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/** Temporary lockout after repeated failed logins. */
@Component
public class LoginAttempts implements AuthenticationSuccessHandler, AuthenticationFailureHandler {

    private static final Logger LOG = LoggerFactory.getLogger(LoginAttempts.class);
    private static final int MAX_FAILURES = 5;
    private static final Duration LOCK_TIME = Duration.ofMinutes(1);

    private record Failures(int count, Instant last) {
    }

    private final Map<String, Failures> failures = new ConcurrentHashMap<>();

    public boolean isLocked(String username) {
        Failures current = failures.get(username);
        if (current == null || current.last().plus(LOCK_TIME).isBefore(Instant.now())) {
            failures.remove(username);
            return false;
        }
        return current.count() >= MAX_FAILURES;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException {
        failures.remove(authentication.getName());
        response.setStatus(HttpServletResponse.SC_OK);
    }

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response,
            AuthenticationException exception) throws IOException {
        String username = request.getParameter("username");
        if (username != null && username.length() <= 20 && !isLocked(username)) {
            Failures updated = failures.merge(username, new Failures(1, Instant.now()),
                    (old, one) -> new Failures(old.count() + 1, one.last()));
            if (updated.count() == MAX_FAILURES) {
                LOG.warn("Login locked after {} failed attempts", MAX_FAILURES);
            }
        }
        // Same answer whether the password is wrong or the account is locked
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    }
}
