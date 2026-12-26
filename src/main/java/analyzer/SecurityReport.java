package analyzer;

import java.util.List;

public class SecurityReport {
    private final int totalScore;
    private final String strengthLabel;
    private final List<String> passedRules;
    private final List<String> failedRules;
    private final List<String> feedbackList;

    public SecurityReport(
            int totalScore,
            String strengthLabel,
            List<String> passedRules,
            List<String> failedRules,
            List<String> feedbackList
    ) {
        this.totalScore = totalScore;
        this.strengthLabel = strengthLabel;
        this.passedRules = List.copyOf(passedRules);
        this.failedRules = List.copyOf(failedRules);
        this.feedbackList = List.copyOf(feedbackList);
    }

    public int getTotalScore() {
        return totalScore;
    }

    public String getStrengthLabel() {
        return strengthLabel;
    }

    public List<String> getPassedRules() {
        return passedRules;
    }

    public List<String> getFailedRules() {
        return failedRules;
    }

    public List<String> getFeedbackList() {
        return feedbackList;
    }

    public String formatReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Password Strength Report ===\n");
        sb.append("Score: ").append(totalScore).append("/100 (").append(strengthLabel).append(")\n");

        sb.append("\nPassed Rules:\n");
        if (passedRules.isEmpty()) {
            sb.append("  - None\n");
        } else {
            for (String rule : passedRules) {
                sb.append("  - ").append(rule).append("\n");
            }
        }

        sb.append("\nFailed Rules:\n");
        if (failedRules.isEmpty()) {
            sb.append("  - None\n");
        } else {
            for (String rule : failedRules) {
                sb.append("  - ").append(rule).append("\n");
            }
        }

        if (!feedbackList.isEmpty()) {
            sb.append("\nSuggestions:\n");
            for (String feedback : feedbackList) {
                sb.append("  - ").append(feedback).append("\n");
            }
        }

        return sb.toString().trim();
    }
}