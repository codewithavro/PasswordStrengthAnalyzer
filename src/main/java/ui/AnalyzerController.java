package ui;

import analyzer.PasswordAnalyzer;
import analyzer.SecurityReport;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

public final class AnalyzerController {
    private final PasswordAnalyzer analyzer;
    private final List<String> historyEntries = new CopyOnWriteArrayList<>();
    private boolean maskInput = true;
    private String activeThemeResource = "/ui/theme.css";

    public AnalyzerController(PasswordAnalyzer analyzer) {
        this.analyzer = Objects.requireNonNull(analyzer, "analyzer cannot be null");
    }

    public SecurityReport evaluate(String rawPassword, Consumer<SecurityReport> onReport) {
        SecurityReport report = ThemeLoader.analyzeText(analyzer, rawPassword);
        historyEntries.add(Instant.now() + " | " + report.getTotalScore() + "/100 (" + report.getStrengthLabel() + ")");
        if (onReport != null) {
            onReport.accept(report);
        }
        return report;
    }

    public void setMaskInput(boolean maskInput) {
        this.maskInput = maskInput;
    }

    public boolean isMaskInput() {
        return maskInput;
    }

    public void setActiveThemeResource(String resourcePath) {
        if (resourcePath != null && !resourcePath.isBlank()) {
            this.activeThemeResource = resourcePath;
        }
    }

    public String getActiveThemeResource() {
        return activeThemeResource;
    }

    public List<String> getHistoryEntries() {
        return List.copyOf(historyEntries);
    }

    public void clearHistory() {
        historyEntries.clear();
    }
}
