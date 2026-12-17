package ec.edu.ups.bank;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

/** Downloads account statements. */
@RestController
public class StatementController {

    private final Path directory;

    public StatementController(@Value("${statements.dir}") Path directory) {
        this.directory = directory.toAbsolutePath().normalize();
    }

    @GetMapping("/api/statements")
    public Map<String, String> statement(@RequestParam String file) {
        // FLAW: path traversal (CWE-22) and no owner check
        Path path = directory.resolve(file).normalize();
        // Lab safety limit, NOT a security control: never leave the lab data folder
        if (!path.startsWith(directory.getParent())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "File outside the lab");
        }
        try {
            return Map.of("content", Files.readString(path));
        } catch (IOException exception) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}
