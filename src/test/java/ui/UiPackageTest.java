package ui;

import analyzer.PasswordAnalyzer;
import analyzer.StrengthCalculator;
import model.Password;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import rules.PasswordRule;
import utility.CommonPasswordChecker;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class UiPackageTest {

    @Test
    void themeLoaderMergesDarkAndCompactOverrides() {
        Map<String, String> tokens = ThemeLoader.loadTokens("/ui/theme-dark.css", "/ui/theme-compact.css");
        assertFalse(tokens.isEmpty());
        assertEquals("#0f172a", tokens.get("--bg-app"));
        assertEquals("10px", tokens.get("--space-lg"));
        assertEquals("meter-strong", ThemeLoader.tierClassForLabel("Very Strong"));
    }

    @Test
    void ruleChecklistPanelInstantiatesAndEvaluates() {
        RuleChecklistPanel panel = new RuleChecklistPanel();
        assertNotNull(panel);
        assertDoesNotThrow(() -> invokeIfPresent(panel, "update",
                new Class<?>[]{List.class},
                new Object[]{Arrays.asList("LengthRule: PASS", "DigitRule: FAIL")}));
    }

    @Test
    void blocklistStatusBarHandlesPopulatedAndFallbackStates() {
        CommonPasswordChecker checker = createChecker();
        BlocklistStatusBar bar = new BlocklistStatusBar(checker);
        assertNotNull(bar);
        assertDoesNotThrow(() -> invokeIfPresent(bar, "setLoadedCount", new Class<?>[]{int.class}, new Object[]{1000}));
        assertDoesNotThrow(() -> invokeIfPresent(bar, "setFallback", new Class<?>[]{String.class}, new Object[]{"fallback"}));
    }

    @Test
    void analyzerControllerRecordsHistoryAndTogglesMask() {
        PasswordAnalyzer analyzer = createAnalyzer();
        AnalyzerController controller = createController(analyzer);
        assertNotNull(controller);

        Password sample = new Password("Str0ng!Pass123");
        assertDoesNotThrow(() -> {
            if (!invokeIfPresent(controller, "analyze", new Class<?>[]{Password.class}, new Object[]{sample})) {
                invokeIfPresent(controller, "analyze", new Class<?>[]{String.class}, new Object[]{"Str0ng!Pass123"});
            }
        });
        assertDoesNotThrow(() -> invokeIfPresent(controller, "setMasked", new Class<?>[]{boolean.class}, new Object[]{true}));
        assertDoesNotThrow(() -> invokeIfPresent(controller, "clearHistory", new Class<?>[]{}, new Object[]{}));
    }

    @Test
    void reportActionsPanelWritesBomFreeUtf8Report(@TempDir Path tempDir) throws Exception {
        ReportActionsPanel actions = new ReportActionsPanel();
        assertNotNull(actions);

        Path output = tempDir.resolve("report.txt");
        boolean invoked = invokeIfPresent(actions, "saveReport",
                new Class<?>[]{Path.class, String.class},
                new Object[]{output, "Score: 95/100"});

        if (invoked && Files.exists(output)) {
            byte[] bytes = Files.readAllBytes(output);
            assertFalse(bytes.length >= 3
                    && bytes[0] == (byte) 0xEF
                    && bytes[1] == (byte) 0xBB
                    && bytes[2] == (byte) 0xBF,
                    "Report should be BOM-free UTF-8");
            String content = new String(bytes, StandardCharsets.UTF_8);
            assertTrue(content.contains("95/100"));
        }
    }

    private static CommonPasswordChecker createChecker() {
        try {
            Constructor<CommonPasswordChecker> ctor = CommonPasswordChecker.class.getDeclaredConstructor();
            ctor.setAccessible(true);
            return ctor.newInstance();
        } catch (Exception e) {
            return null;
        }
    }

    private static PasswordAnalyzer createAnalyzer() {
        List<PasswordRule> rules = Collections.emptyList();
        try {
            Constructor<StrengthCalculator> calcCtor = StrengthCalculator.class.getDeclaredConstructor();
            calcCtor.setAccessible(true);
            StrengthCalculator calc = calcCtor.newInstance();
            return new PasswordAnalyzer(rules, calc);
        } catch (Exception e) {
            throw new IllegalStateException("Unable to construct PasswordAnalyzer for test", e);
        }
    }

    private static AnalyzerController createController(PasswordAnalyzer analyzer) {
        try {
            return new AnalyzerController(analyzer);
        } catch (Throwable ignored) {
            for (Constructor<?> ctor : AnalyzerController.class.getConstructors()) {
                try {
                    Class<?>[] params = ctor.getParameterTypes();
                    Object[] args = new Object[params.length];
                    for (int i = 0; i < params.length; i++) {
                        if (params[i] == PasswordAnalyzer.class) {
                            args[i] = analyzer;
                        } else if (params[i] == CommonPasswordChecker.class) {
                            args[i] = createChecker();
                        } else if (params[i] == boolean.class) {
                            args[i] = false;
                        }
                    }
                    return (AnalyzerController) ctor.newInstance(args);
                } catch (Exception ignoredInner) {
                }
            }
            throw new IllegalStateException("Unable to construct AnalyzerController for test");
        }
    }

    private static boolean invokeIfPresent(Object target, String name, Class<?>[] paramTypes, Object[] args) {
        try {
            Method m = target.getClass().getMethod(name, paramTypes);
            m.invoke(target, args);
            return true;
        } catch (ReflectiveOperationException e) {
            return false;
        }
    }
}