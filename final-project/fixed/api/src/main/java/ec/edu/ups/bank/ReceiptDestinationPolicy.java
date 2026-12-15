package ec.edu.ups.bank;

import java.net.URI;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

/** Allow list of destinations the server may call. */
@Component
public class ReceiptDestinationPolicy {

    private static final Logger LOG = LoggerFactory.getLogger(ReceiptDestinationPolicy.class);
    private static final Pattern RECEIPT_PATH = Pattern.compile("/receipts/\\d{1,10}");

    private final URI allowed;

    public ReceiptDestinationPolicy(@Value("${receipts.allowed-origin}") URI allowed) {
        this.allowed = allowed;
    }

    /** Returns an address built from trusted parts; only the receipt path comes from the client. */
    public URI requireAllowed(URI url) {
        boolean sameOrigin = allowed.getScheme().equals(url.getScheme())
                && allowed.getAuthority().equals(url.getRawAuthority());
        if (!sameOrigin || url.getRawQuery() != null || url.getRawPath() == null
                || !RECEIPT_PATH.matcher(url.getRawPath()).matches()) {
            LOG.warn("DENIED receipt import: destination not allowed");
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Destination not allowed");
        }
        return allowed.resolve(url.getRawPath());
    }
}
