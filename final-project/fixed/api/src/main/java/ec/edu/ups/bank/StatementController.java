package ec.edu.ups.bank;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.Principal;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** Downloads account statements. */
@RestController
public class StatementController {

    private static final Logger LOG = LoggerFactory.getLogger(StatementController.class);
    private static final Pattern FILE_NAME = Pattern.compile("([a-z]{1,20})-\\d{4}-\\d{2}\\.txt");

    private final Path directory;

    public StatementController(@Value("${statements.dir}") Path directory) {
        this.directory = directory.toAbsolutePath().normalize();
    }

    @GetMapping("/api/statements")
    public Map<String, String> statement(@RequestParam String file, Principal principal) {
        // FIX V11: strict file name (no separators), inside the folder and owned by the user
        Matcher name = FILE_NAME.matcher(file);
        if (!name.matches() || !name.group(1).equals(principal.getName())) {
            LOG.warn("DENIED user={} statement", principal.getName());
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        try {
            return Map.of("content", Files.readString(directory.resolve(name.group())));
        } catch (IOException exception) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}
