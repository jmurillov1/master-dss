package ec.edu.ups.bank;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.RequestPostProcessor;
import org.springframework.transaction.annotation.Transactional;

import com.sun.net.httpserver.HttpServer;

import jakarta.servlet.http.Cookie;

/**
 * VULNERABLE VERSION: these tests pass while the flaws exist. They document each
 * attack, so they must never be read as the expected behaviour.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AccessControlTest {

    private static final String PASSWORD = UUID.randomUUID().toString();
    private static final String ATTACKER_ORIGIN = "http://localhost:4000";

    private static final String SECRET = "internal secret";
    private static final String RECEIPT = "receipt 1001";
    private static final HttpServer INTRANET = startIntranet();
    private static final String intranet = "http://localhost:" + INTRANET.getAddress().getPort();

    /** Stands in for the internal network during the tests. */
    private static HttpServer startIntranet() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 0), 0);
            server.createContext("/", exchange -> {
                byte[] body = (exchange.getRequestURI().getPath().startsWith("/receipts/") ? RECEIPT : SECRET)
                        .getBytes(StandardCharsets.UTF_8);
                exchange.sendResponseHeaders(200, body.length);
                exchange.getResponseBody().write(body);
                exchange.close();
            });
            server.start();
            return server;
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }

    @DynamicPropertySource
    static void demoPassword(DynamicPropertyRegistry registry) {
        registry.add("demo.password", () -> PASSWORD);
        registry.add("statements.dir", () -> "data/statements");
    }

    @Autowired
    private MockMvc mvc;

    private static RequestPostProcessor ana() {
        return user("ana").roles("CUSTOMER");
    }

    private static MockHttpServletRequestBuilder transfer(String amount) {
        return post("/api/transfers").param("to", "2").param("amount", amount).with(ana());
    }

    private void assertBalance(double expected) throws Exception {
        mvc.perform(get("/api/me").with(ana())).andExpect(jsonPath("$.balance").value(expected));
    }

    @Test
    void anonymousRequestIsRejected() throws Exception {
        mvc.perform(get("/api/me")).andExpect(status().isUnauthorized());
    }

    @Test
    void flawAnyUserReadsAForeignAccount() throws Exception {
        mvc.perform(get("/api/accounts/2").with(ana()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.owner").value("bruno"));
    }

    @Test
    void flawTransferWithoutTokenIsAccepted() throws Exception {
        mvc.perform(transfer("10")).andExpect(status().isOk());
        assertBalance(1490.00);
    }

    @Test
    void transferWithMoreThanTwoDecimalsIsRejected() throws Exception {
        mvc.perform(transfer("0.005")).andExpect(status().isBadRequest());
        assertBalance(1500.00);
    }

    @Test
    void flawOtherOriginMayReadWithCredentials() throws Exception {
        mvc.perform(get("/api/me").header("Origin", ATTACKER_ORIGIN).with(ana()))
                .andExpect(header().string("Access-Control-Allow-Origin", ATTACKER_ORIGIN))
                .andExpect(header().string("Access-Control-Allow-Credentials", "true"));
    }

    @Test
    void flawLogoutByGetClosesTheSession() throws Exception {
        MockHttpSession session = (MockHttpSession) mvc.perform(formLogin().user("ana").password(PASSWORD))
                .andExpect(status().isOk())
                .andReturn()
                .getRequest()
                .getSession(false);
        mvc.perform(get("/logout").session(session)).andExpect(status().is3xxRedirection());
        assertTrue(session.isInvalid());
    }

    @Test
    void unknownUserAndWrongPasswordGetTheSameAnswer() throws Exception {
        for (String username : new String[] {"ana", "nobody"}) {
            mvc.perform(formLogin().user(username).password("wrong"))
                    .andExpect(status().isUnauthorized())
                    .andExpect(content().string(""));
        }
    }

    @Test
    void loginIsLockedAfterFiveFailures() throws Exception {
        for (int i = 0; i < 5; i++) {
            mvc.perform(formLogin().user("bruno").password("wrong")).andExpect(status().isUnauthorized());
        }
        mvc.perform(formLogin().user("bruno").password(PASSWORD)).andExpect(status().isUnauthorized());
    }

    @Test
    void flawTransferFromAForeignAccountIsAccepted() throws Exception {
        mvc.perform(post("/api/transfers").param("from", "2").param("to", "3").param("amount", "5").with(ana()))
                .andExpect(status().isOk());
        mvc.perform(get("/api/accounts/2").with(ana()))
                .andExpect(jsonPath("$.balance").value(815.00));
    }

    @Test
    void flawAnonymousListsAllUsers() throws Exception {
        mvc.perform(get("/api/admin/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3));
    }

    @Test
    void flawCustomerListsAllUsers() throws Exception {
        mvc.perform(get("/api/admin/users").with(ana()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3));
    }

    @Test
    void flawRoleCookieGrantsAdminAccess() throws Exception {
        mvc.perform(get("/api/admin/audit").with(ana()))
                .andExpect(status().isForbidden());
        mvc.perform(get("/api/admin/audit").cookie(new Cookie("role", "admin")).with(ana()))
                .andExpect(status().isOk());
    }

    @Test
    void flawServerFetchesAnInternalAddress() throws Exception {
        mvc.perform(post("/api/receipts/import").param("url", intranet + "/admin/secrets").with(ana()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").value(SECRET));
    }

    @Test
    void flawStatementReadsAFileOutsideItsFolder() throws Exception {
        mvc.perform(get("/api/statements").param("file", "../internal-notes.txt").with(ana()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").value(org.hamcrest.Matchers.containsString("NOTAS INTERNAS")));
    }

    @Test
    void flawRecipientSearchExposesPrivateData() throws Exception {
        mvc.perform(get("/api/recipients").param("q", "bruno").with(ana()))
                .andExpect(jsonPath("$[0].NATIONAL_ID").value("0000000002"))
                .andExpect(jsonPath("$[0].BALANCE").value(820.00));
    }

    @Test
    void legitimateReceiptIsImported() throws Exception {
        mvc.perform(post("/api/receipts/import").param("url", intranet + "/receipts/1001").with(ana()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").value(RECEIPT));
    }

    @Test
    void ownStatementIsDownloaded() throws Exception {
        mvc.perform(get("/api/statements").param("file", "ana-2026-11.txt").with(ana()))
                .andExpect(status().isOk());
    }
}
