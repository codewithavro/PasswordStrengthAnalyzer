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

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import java.util.Map;

public final class SwingDesktopApp {
    private SwingDesktopApp() {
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
        AnalyzerFrame model = new AnalyzerFrame(analyzer, checker);
        Map<String, String> tokens = model.activeThemeTokens();

        SwingUtilities.invokeLater(() -> buildAndShow(model, tokens));
    }

    private static void buildAndShow(AnalyzerFrame model, Map<String, String> tokens) {
        JFrame window = new JFrame("Password Strength Analyzer");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setMinimumSize(new Dimension(560, 440));
        window.setLayout(new BorderLayout(12, 12));

        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        // Top input row
        JPanel inputPanel = new JPanel(new BorderLayout(8, 8));
        JLabel prompt = new JLabel("Enter password:");
        prompt.setFont(prompt.getFont().deriveFont(Font.BOLD, 14f));

        JPasswordField passwordField = new JPasswordField();
        char defaultEcho = passwordField.getEchoChar();

        JCheckBox showPassword = new JCheckBox("Show");
        showPassword.addActionListener(e ->
                passwordField.setEchoChar(showPassword.isSelected() ? (char) 0 : defaultEcho)
        );

        JButton analyzeBtn = new JButton("Analyze");
        JPanel rightControls = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        rightControls.add(showPassword);
        rightControls.add(analyzeBtn);

        inputPanel.add(prompt, BorderLayout.NORTH);
        inputPanel.add(passwordField, BorderLayout.CENTER);
        inputPanel.add(rightControls, BorderLayout.EAST);

        // Score bar & label
        JPanel scorePanel = new JPanel(new BorderLayout(8, 6));
        JLabel statusLabel = new JLabel("Score: 0/100 (Enter a password)");
        statusLabel.setFont(statusLabel.getFont().deriveFont(Font.BOLD, 13f));

        JProgressBar strengthBar = new JProgressBar(0, 100);
        strengthBar.setStringPainted(true);
        strengthBar.setValue(0);

        scorePanel.add(statusLabel, BorderLayout.NORTH);
        scorePanel.add(strengthBar, BorderLayout.CENTER);

        // Detailed report area
        JTextArea reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        reportArea.setLineWrap(true);
        reportArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(reportArea);

        // Footer with loaded theme token count
        JLabel footer = new JLabel("Loaded theme tokens: " + tokens.size());
        footer.setFont(footer.getFont().deriveFont(Font.PLAIN, 11f));

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.add(scorePanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        root.add(inputPanel, BorderLayout.NORTH);
        root.add(centerPanel, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);

        Runnable updateReport = () -> {
            String candidate = new String(passwordField.getPassword());
            if (candidate.isEmpty()) {
                statusLabel.setText("Score: 0/100 (Enter a password)");
                strengthBar.setValue(0);
                strengthBar.setForeground(Color.GRAY);
                reportArea.setText("");
                return;
            }
            SecurityReport report = model.analyzePreview(candidate);
            int score = report.getTotalScore();
            statusLabel.setText("Score: " + score + "/100 (" + report.getStrengthLabel() + ")");
            strengthBar.setValue(score);
            if (score >= 80) {
                strengthBar.setForeground(new Color(46, 160, 67));
            } else if (score >= 50) {
                strengthBar.setForeground(new Color(210, 153, 34));
            } else {
                strengthBar.setForeground(new Color(207, 34, 46));
            }
            reportArea.setText(report.formatReport());
            reportArea.setCaretPosition(0);
        };

        analyzeBtn.addActionListener(e -> updateReport.run());
        passwordField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) { updateReport.run(); }
            @Override
            public void removeUpdate(DocumentEvent e) { updateReport.run(); }
            @Override
            public void changedUpdate(DocumentEvent e) { updateReport.run(); }
        });

        window.setContentPane(root);
        window.pack();
        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }
}