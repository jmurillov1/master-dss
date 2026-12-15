package ec.edu.ups.bank;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** Imports a payment receipt from a URL. */
@RestController
public class ReceiptController {

    private final HttpClient client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(3)).build();
    private final List<String> labHosts;

    public ReceiptController(@Value("${lab.hosts}") List<String> labHosts) {
        this.labHosts = labHosts;
    }

    @PostMapping("/api/receipts/import")
    public Map<String, String> importReceipt(@RequestParam URI url) throws InterruptedException {
        // Lab safety limit, NOT a security control: keeps the demo inside the lab
        if (url.getHost() == null || !labHosts.contains(url.getHost())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Destination outside the lab");
        }
        try {
            // FLAW: SSRF (CWE-918). The server visits any address and path the client asks for.
            HttpRequest request = HttpRequest.newBuilder(url).timeout(Duration.ofSeconds(3)).build();
            return Map.of("content", client.send(request, HttpResponse.BodyHandlers.ofString()).body());
        } catch (IOException | IllegalArgumentException exception) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY);
        }
    }
}
