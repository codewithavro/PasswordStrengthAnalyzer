package ui;

import analyzer.PasswordAnalyzer;
import analyzer.SecurityReport;
import analyzer.StrengthCalculator;
import rules.CommonPasswordRule;
import rules.DigitRule;
import rules.LengthRule;
import rules.LowerCaseRule;
import rules.PasswordRule;
import rules.RepetitionRule;
import rules.SpecialCharacterRule;
import rules.UppercaseRule;
import utility.CommonPasswordChecker;

import java.util.List;
import java.util.Map;

public final class UiLauncher {
    private UiLauncher() {
    }

    public static void main(String[] args) {
        List<PasswordRule> rules = List.of(
                new LengthRule(),
                new UppercaseRule(),
                new LowerCaseRule(),
                new DigitRule(),
                new SpecialCharacterRule(),
                new RepetitionRule(),
                new CommonPasswordRule()
        );

        PasswordAnalyzer analyzer = new PasswordAnalyzer(rules, new StrengthCalculator());
        CommonPasswordChecker checker = new CommonPasswordChecker();
        AnalyzerFrame frame = new AnalyzerFrame(analyzer, checker);

        Map<String, String> tokens = frame.activeThemeTokens();
        SecurityReport preview = frame.analyzePreview("Str0ng!Pass123");

        System.out.println("Loaded theme tokens: " + tokens.size());
        System.out.println("Preview score: " + preview.getTotalScore() + "/100 (" + preview.getStrengthLabel() + ")");
    }
}