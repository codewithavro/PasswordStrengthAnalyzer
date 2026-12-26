package ui;

import java.util.List;

public final class StrengthHistoryDialog {
    public String renderSummary(List<String> entries) {
        if (entries == null || entries.isEmpty()) {
            return "No session evaluations recorded.";
        }
        return String.join(System.lineSeparator(), entries);
    }
}
