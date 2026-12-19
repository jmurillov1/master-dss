package ec.edu.ups.bank;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Fictitious demo users. The shared password comes from configuration, not from code.
 *
 * <p>An unknown user is reported only through {@link #loadUserByUsername}, as Spring Security expects.
 * {@code DaoAuthenticationProvider} turns it into the same {@code BadCredentialsException} as a wrong password
 * and still checks a dummy password, so neither the answer nor its timing reveals which users exist.
 */
@Service
public class DemoUserDetailsService implements UserDetailsService {

    private final Map<String, String> hashes;
    private final LoginAttempts attempts;

    public DemoUserDetailsService(PasswordEncoder encoder, LoginAttempts attempts,
            @Value("${demo.password}") String password) {
        this.hashes = Stream.of("ana", "bruno", "mallory", "admin")
                .collect(Collectors.toMap(Function.identity(), name -> encoder.encode(password)));
        this.attempts = attempts;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        String hash = hashes.get(username);
        if (hash == null) {
            throw new UsernameNotFoundException("Bad credentials");
        }
        return User.withUsername(username)
                .password(hash)
                .roles("admin".equals(username) ? "ADMIN" : "CUSTOMER")
                .accountLocked(attempts.isLocked(username))
                .build();
    }
}
