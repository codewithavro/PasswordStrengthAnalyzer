package ui;

import analyzer.PasswordAnalyzer;
import analyzer.SecurityReport;
import model.Password;
import utility.CommonPasswordChecker;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class ThemeLoader {
    private static final String BASE_THEME = "/ui/theme.css";

    private ThemeLoader() {
    }

    public static Map<String, String> loadTokens(String... extraResources) {
        Map<String, String> tokens = new LinkedHashMap<>();
        mergeResource(BASE_THEME, tokens);
        if (extraResources != null) {
            for (String resource : extraResources) {
                if (resource != null && !resource.isBlank()) {
                    mergeResource(resource, tokens);
                }
            }
        }
        return Collections.unmodifiableMap(tokens);
    }

    private static void mergeResource(String resourcePath, Map<String, String> target) {
        try (InputStream in = ThemeLoader.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                return;
            }
            String css = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            for (String line : css.split("\\R")) {
                String trimmed = line.trim();
                int colon = trimmed.indexOf(':');
                if (trimmed.startsWith("--") && colon > 2) {
                    String key = trimmed.substring(0, colon).trim();
                    String val = trimmed.substring(colon + 1).trim();
                    if (val.endsWith(";")) {
                        val = val.substring(0, val.length() - 1).trim();
                    }
                    target.put(key, val);
                }
            }
        } catch (IOException ignored) {
        }
    }

    public static String tierClassForLabel(String strengthLabel) {
        if (strengthLabel == null) {
            return "meter-weak";
        }
        return switch (strengthLabel.toLowerCase()) {
            case "strong", "very strong" -> "meter-strong";
            case "good" -> "meter-good";
            case "fair" -> "meter-fair";
            default -> "meter-weak";
        };
    }

    public static CommonPasswordChecker reloadChecker(CommonPasswordChecker current, Set<String> extraWords) {
        Objects.requireNonNull(current, "current checker cannot be null");
        if (extraWords == null || extraWords.isEmpty()) {
            return current;
        }
        return new CommonPasswordChecker(extraWords);
    }

    public static SecurityReport analyzeText(PasswordAnalyzer analyzer, String rawPassword) {
        return analyzer.analyze(new Password(rawPassword == null ? "" : rawPassword));
    }
}
