package ec.edu.ups.bank;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class UsersConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /** Fictitious demo users. The shared password comes from configuration, not from code. */
    @Bean
    UserDetailsService users(PasswordEncoder encoder, LoginAttempts attempts,
            @Value("${demo.password}") String password) {
        Map<String, String> hashes = Stream.of("ana", "bruno", "mallory", "admin")
                .collect(Collectors.toMap(Function.identity(), name -> encoder.encode(password)));
        return username -> {
            String hash = hashes.get(username);
            if (hash == null) {
                throw new UsernameNotFoundException("Unknown user");
            }
            return User.withUsername(username)
                    .password(hash)
                    .roles("admin".equals(username) ? "ADMIN" : "CUSTOMER")
                    .accountLocked(attempts.isLocked(username))
                    .build();
        };
    }
}
