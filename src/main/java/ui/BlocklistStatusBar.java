package ui;

import utility.CommonPasswordChecker;

import java.util.Objects;

public final class BlocklistStatusBar {
    private final CommonPasswordChecker checker;

    public BlocklistStatusBar(CommonPasswordChecker checker) {
        this.checker = Objects.requireNonNull(checker, "checker cannot be null");
    }

    public String statusText() {
        int count = checker.size();
        return count > 0
                ? "Blocklist active: " + count + " entries loaded"
                : "Blocklist fallback active";
    }

    public String statusStyleClass() {
        return checker.size() > 0 ? "status-ok" : "status-warn";
    }
}
