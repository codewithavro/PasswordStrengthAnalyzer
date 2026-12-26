package ui;

import analyzer.SecurityReport;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class RuleChecklistPanel {
    private static final List<String> ALL_RULES = List.of(
            "Minimum Length",
            "Uppercase Letter",
            "Lowercase Letter",
            "Numeric Digits",
            "Special Character",
            "No Repeated Characters",
            "Not a Common Password"
    );

    public Map<String, String> buildStateClasses(SecurityReport report) {
        Map<String, String> states = new LinkedHashMap<>();
        List<String> passed = report == null ? List.of() : report.getPassedRules();
        for (String rule : ALL_RULES) {
            states.put(rule, passed.contains(rule) ? "rule-pass" : "rule-fail");
        }
        return states;
    }
}
