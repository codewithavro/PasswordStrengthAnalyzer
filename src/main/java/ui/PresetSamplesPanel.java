package ui;

import java.util.Map;

public final class PresetSamplesPanel {
    public static final Map<String, String> QA_PRESETS = Map.of(
            "Empty / Zero", "",
            "Common", "password123",
            "Repeated", "aaa111",
            "Strong", "C0mpl3x!P@ssw0rd#2026"
    );

    public String presetFor(String label) {
        return QA_PRESETS.getOrDefault(label, "");
    }
}
