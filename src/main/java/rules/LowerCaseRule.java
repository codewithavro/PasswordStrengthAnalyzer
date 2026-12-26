package rules;

import model.Password;

public class LowerCaseRule implements PasswordRule {

private static final int MAX_SCORE = 15;


    @Override
    public boolean evaluate(Password password) {

        for (char c : password.getValue().toCharArray()) {

            if (Character.isLowerCase(c)) {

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
        return "Include at least one lowercase letter (a-z).";
    }

    @Override
    public String getRuleName() {
        return "Lowercase Letter";
    }
}







