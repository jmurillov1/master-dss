package ec.edu.ups.bank;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** Imports a payment receipt from a URL. */
@RestController
public class ReceiptController {

    // Redirects are not followed (default), so an allowed server cannot send us elsewhere
    private final HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(3)).build();
    private final ReceiptDestinationPolicy policy;

    public ReceiptController(ReceiptDestinationPolicy policy) {
        this.policy = policy;
    }

    @PostMapping("/api/receipts/import")
    public Map<String, String> importReceipt(@RequestParam URI url) throws InterruptedException {
        // FIX V10: only allow-listed destinations
        URI destination = policy.requireAllowed(url);
        try {
            HttpRequest request = HttpRequest.newBuilder(destination).timeout(Duration.ofSeconds(3)).build();
            return Map.of("content", client.send(request, HttpResponse.BodyHandlers.ofString()).body());
        } catch (IOException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY);
        }
    }
}
