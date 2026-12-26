package  rules;

import model.Password;

public class SpecialCharacterRule implements  PasswordRule{

    private static final int MAX_SCORE = 15;

    @Override
    public boolean evaluate(Password password) {
        for (char c : password.getValue().toCharArray()) {
            if (!Character.isLetterOrDigit(c) && !Character.isWhitespace(c)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public int getScore(Password password) {
        return evaluate(password) ? MAX_SCORE : 0;
    }

    @Override
    public String getFeedback() {
        return "Include at least one special character (e.g., !, @, #, $, %).";
    }

    @Override
    public String getRuleName() {
        return "Special Character";
    }
}