package ui;

import analyzer.SecurityReport;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class ReportActionsPanel {
    public String formatForClipboard(SecurityReport report) {
        Objects.requireNonNull(report, "report cannot be null");
        return report.formatReport();
    }

    public Path saveReport(SecurityReport report, Path destination) throws IOException {
        Objects.requireNonNull(report, "report cannot be null");
        Objects.requireNonNull(destination, "destination cannot be null");
        Files.writeString(destination, report.formatReport(), StandardCharsets.UTF_8);
        return destination;
    }
}
