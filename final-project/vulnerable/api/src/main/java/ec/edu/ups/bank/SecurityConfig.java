package ec.edu.ups.bank;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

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
                .cors(cors -> cors.configurationSource(corsSource()))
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

    private CorsConfigurationSource corsSource() {
        CorsConfiguration config = new CorsConfiguration();
        // FLAW: any origin can read responses using the victim's cookie (CWE-942)
        config.setAllowedOriginPatterns(List.of("*"));
        config.addAllowedMethod("*");
        config.addAllowedHeader("*");
        config.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
