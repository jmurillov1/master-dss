package ec.edu.ups.bank;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

import jakarta.servlet.http.Cookie;

/** VULNERABLE VERSION: contains A01 flaws on purpose. Educational use only. */
@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http, LoginAttempts attempts) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/csrf").permitAll()
                        // FLAW: an administration page was left open to anonymous users (CWE-425)
                        .requestMatchers("/api/admin/users").permitAll()
                        .anyRequest().authenticated())
                // FLAW: CSRF protection disabled (CWE-352)
                .csrf(csrf -> csrf.disable())
                .formLogin(form -> form
                        .successHandler((request, response, authentication) -> {
                            // FLAW: the role is handed to the client, which can change it
                            boolean admin = authentication.getAuthorities().stream()
                                    .anyMatch(authority -> "ROLE_ADMIN".equals(authority.getAuthority()));
                            Cookie role = new Cookie("role", admin ? "admin" : "customer");
                            role.setHttpOnly(true);
                            role.setPath("/");
                            response.addCookie(role);
                            attempts.onAuthenticationSuccess(request, response, authentication);
                        })
                        .failureHandler(attempts))
                .exceptionHandling(errors -> errors
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)));
        return http.build();
    }
}
