package utility;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class CommonPasswordChecker {
    private static final String RESOURCE_PATH = "/common-passwords.txt";
    private static final Set<String> FALLBACK_PASSWORDS = Set.of(
            "password",
            "password123",
            "123456",
            "qwerty",
            "letmein",
            "admin"
    );

    private final Set<String> commonPasswords;

    public CommonPasswordChecker() {
        this.commonPasswords = loadBlocklist(RESOURCE_PATH);
    }

    public CommonPasswordChecker(Set<String> extraPasswords) {
        Set<String> combined = new HashSet<>(loadBlocklist(RESOURCE_PATH));
        if (extraPasswords != null) {
            for (String entry : extraPasswords) {
                String normalized = normalize(entry);
                if (!normalized.isEmpty()) {
                    combined.add(normalized);
                }
            }
        }
        this.commonPasswords = Collections.unmodifiableSet(combined);
    }

    public boolean isCommonPassword(String candidate) {
        String normalized = normalize(candidate);
        return !normalized.isEmpty() && commonPasswords.contains(normalized);
    }


    public boolean isCommon(String candidate) {
        return isCommonPassword(candidate);
    }
    public int size() {
        return commonPasswords.size();
    }

    private Set<String> loadBlocklist(String resourcePath) {
        Set<String> loaded = new HashSet<>();
        InputStream stream = CommonPasswordChecker.class.getResourceAsStream(resourcePath);

        if (stream != null) {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String normalized = normalize(line);
                    if (!normalized.isEmpty() && !normalized.startsWith("#")) {
                        loaded.add(normalized);
                    }
                }
            } catch (IOException ignored) {
                // Fall back below if the resource cannot be read.
            }
        }

        if (loaded.isEmpty()) {
            loaded.addAll(FALLBACK_PASSWORDS);
        }
        return Collections.unmodifiableSet(loaded);
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }
}
