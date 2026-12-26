package analyzer;

import model.Password;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import rules.CommonPasswordRule;
import rules.DigitRule;
import rules.LengthRule;
import rules.LowerCaseRule;
import rules.PasswordRule;
import rules.RepetitionRule;
import rules.SpecialCharacterRule;
import rules.UppercaseRule;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PasswordAnalyzerTest {

    private PasswordAnalyzer analyzer;

    @BeforeEach
    void setUp() {
        List<PasswordRule> rules = List.of(
                new LengthRule(),
                new UppercaseRule(),
                new LowerCaseRule(),
                new DigitRule(),
                new SpecialCharacterRule(),
                new RepetitionRule(),
                new CommonPasswordRule()
        );
        analyzer = new PasswordAnalyzer(rules, new StrengthCalculator());
    }

    @Test
    void strongPasswordReachesFullHundred() {
        SecurityReport report = analyzer.analyze(new Password("C0mpl3x!P@ssw0rd#2026"));

        assertNotNull(report);
        assertEquals(100, report.getTotalScore());
        assertTrue(report.getTotalScore() >= 0 && report.getTotalScore() <= 100);
    }

    @Test
    void commonPasswordIsPenalized() {
        SecurityReport report = analyzer.analyze(new Password("password123"));

        assertTrue(report.getTotalScore() < 60);
        assertTrue(report.getTotalScore() >= 0);
    }

    @Test
    void repeatedCharactersAreFlagged() {
        SecurityReport repeated = analyzer.analyze(new Password("aaa111"));
        SecurityReport varied = analyzer.analyze(new Password("aB1!eF2@gH3#"));

        assertTrue(repeated.getTotalScore() < varied.getTotalScore());
        assertTrue(repeated.getTotalScore() >= 0);
    }

    @Test
    void emptyPasswordClampsToZero() {
        SecurityReport report = analyzer.analyze(new Password(""));

        assertEquals(0, report.getTotalScore());
    }

    @Test
    void nullPasswordThrowsIllegalArgumentException() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Password(null)
        );
        assertEquals("Password cannot be null.", ex.getMessage());
    }

    @Test
    void veryLongPasswordClampsToHundred() {
        StringBuilder sb = new StringBuilder("A1!b");
        for (int i = 0; i < 512; i++) {
            sb.append(i % 2 == 0 ? 'x' : 'y');
        }
        SecurityReport report = analyzer.analyze(new Password(sb.toString()));

        assertTrue(report.getTotalScore() >= 90 && report.getTotalScore() <= 100);
    }

    @Test
    void scoreAlwaysClampsBetweenZeroAndHundredWithOverWeightedRules() {
        PasswordRule maxRule = new PasswordRule() {
            @Override
            public boolean evaluate(Password password) {
                return true;
            }

            @Override
            public int getScore(Password password) {
                return 250;
            }

            @Override
            public String getFeedback() {
                return "";
            }

            @Override
            public String getRuleName() {
                return "OverMax";
            }
        };

        PasswordAnalyzer overAnalyzer = new PasswordAnalyzer(List.of(maxRule), new StrengthCalculator());
        assertEquals(100, overAnalyzer.analyze(new Password("test")).getTotalScore());
    }
}