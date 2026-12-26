package ui;

import analyzer.PasswordAnalyzer;
import analyzer.SecurityReport;
import utility.CommonPasswordChecker;

import java.util.Map;
import java.util.Objects;

public final class AnalyzerFrame {
    private final AnalyzerController controller;
    private final RuleChecklistPanel checklistPanel = new RuleChecklistPanel();
    private final ReportActionsPanel actionsPanel = new ReportActionsPanel();
    private final BlocklistStatusBar statusBar;
    private final PresetSamplesPanel presetsPanel = new PresetSamplesPanel();
    private final StrengthHistoryDialog historyDialog = new StrengthHistoryDialog();
    private final PolicyInspectorDialog policyDialog = new PolicyInspectorDialog();

    public AnalyzerFrame(PasswordAnalyzer analyzer, CommonPasswordChecker checker) {
        this.controller = new AnalyzerController(Objects.requireNonNull(analyzer, "analyzer cannot be null"));
        this.statusBar = new BlocklistStatusBar(Objects.requireNonNull(checker, "checker cannot be null"));
    }

    public Map<String, String> activeThemeTokens() {
        return ThemeLoader.loadTokens(controller.getActiveThemeResource());
    }

    public SecurityReport analyzePreview(String candidate) {
        return controller.evaluate(candidate, null);
    }

    public AnalyzerController getController() { return controller; }
    public RuleChecklistPanel getChecklistPanel() { return checklistPanel; }
    public ReportActionsPanel getActionsPanel() { return actionsPanel; }
    public BlocklistStatusBar getStatusBar() { return statusBar; }
    public PresetSamplesPanel getPresetsPanel() { return presetsPanel; }
    public StrengthHistoryDialog getHistoryDialog() { return historyDialog; }
    public PolicyInspectorDialog getPolicyDialog() { return policyDialog; }
}
