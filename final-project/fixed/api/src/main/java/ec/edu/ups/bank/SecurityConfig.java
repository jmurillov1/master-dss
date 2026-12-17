package ec.edu.ups.bank;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;

/** FIXED VERSION: deny by default, CSRF tokens and no cross-origin access. */
@Configuration
public class SecurityConfig {

    private static final Logger LOG = LoggerFactory.getLogger(SecurityConfig.class);

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http, LoginAttempts attempts) throws Exception {
        // FIX V6: every route is listed; anything else is denied
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/csrf", "/error").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/me", "/api/accounts/*", "/api/statements",
                                "/api/recipients").hasRole("CUSTOMER")
                        .requestMatchers(HttpMethod.POST, "/api/transfers", "/api/receipts/import").hasRole("CUSTOMER")
                        .requestMatchers(HttpMethod.GET, "/api/admin/users", "/api/admin/audit").hasRole("ADMIN")
                        .anyRequest().denyAll())
                // FIX V2 and V4: CSRF protection stays on (Spring Security default)
                // FIX V3: no CORS rules, so browsers block reads from other origins
                .formLogin(form -> form
                        .successHandler(attempts)
                        .failureHandler(attempts))
                .logout(logout -> logout
                        .logoutSuccessHandler((request, response, authentication) -> response.setStatus(204)))
                .exceptionHandling(errors -> errors
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED))
                        .accessDeniedHandler((request, response, exception) -> {
                            // FIX V5: rejections leave a trace
                            LOG.warn("DENIED {} {} reason={}", request.getMethod(), request.getRequestURI(),
                                    exception.getClass().getSimpleName());
                            response.setStatus(403);
                        }));
        return http.build();
    }
}
