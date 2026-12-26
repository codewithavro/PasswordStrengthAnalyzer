package rules;

import model.Password;

public class LengthRule implements PasswordRule {
    private static final int MIN_LENGTH = 8;
    private static final int STRONG_LENGTH = 12;

    @Override
    public boolean evaluate(Password password) {
        return password.getLength() >= MIN_LENGTH;
    }

    @Override
    public int getScore(Password password) {
        int length = password.getLength();
        if (length >= STRONG_LENGTH) {
            return 25;
        }
        if (length >= MIN_LENGTH) {
            return 15;
        }
        return 0;
    }

    @Override
    public String getFeedback() {
        return "Use at least " + MIN_LENGTH + " characters (" + STRONG_LENGTH + "+ recommended for maximum strength).";
    }

    @Override
    public String getRuleName() {
        return "Minimum Length";
    }
}