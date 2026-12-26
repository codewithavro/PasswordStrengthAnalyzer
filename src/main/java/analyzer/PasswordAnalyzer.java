package analyzer;

import model.Password;
import rules.PasswordRule;

import java.util.ArrayList;
import java.util.List;

public class PasswordAnalyzer {
    private final List<PasswordRule> rules;
    private final StrengthCalculator calculator;

    public PasswordAnalyzer(List<PasswordRule> rules, StrengthCalculator calculator) {
        this.rules = List.copyOf(rules);
        this.calculator = calculator;
    }

    public SecurityReport analyze(Password password) {
        int totalScore = 0;
        List<String> passedRules = new ArrayList<>();
        List<String> failedRules = new ArrayList<>();
        List<String> feedbackList = new ArrayList<>();

        for (PasswordRule rule : rules) {
            int ruleScore = Math.max(0, rule.getScore(password));
            totalScore += ruleScore;

            if (rule.evaluate(password)) {
                passedRules.add(rule.getRuleName());
            } else {
                failedRules.add(rule.getRuleName());
                feedbackList.add(rule.getFeedback());
            }
        }

        int clampedScore = Math.max(0, Math.min(100, totalScore));
        String label = calculator.calculateLabel(clampedScore);

        return new SecurityReport(clampedScore, label, passedRules, failedRules, feedbackList);
    }
}