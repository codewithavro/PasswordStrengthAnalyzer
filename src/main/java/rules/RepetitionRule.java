package rules;

import model.Password;

public class RepetitionRule  implements  PasswordRule {

private  static  final  int MAX_SCORE = 10;

    private  static  final  int MAX_CONSECUTIVE = 3;

    @Override
    public boolean evaluate(Password password) {
        String value = password.getValue().toLowerCase();
        int streak = 1;

        for (int i = 1; i < value.length(); i++) {
            if (value.charAt(i) == value.charAt(i - 1)) {
                streak++;
                if (streak >= MAX_CONSECUTIVE) {
                    return false;
                }
            } else {
                streak = 1;
            }
        }
        return !value.isEmpty();
    }

    @Override
    public int getScore(Password password) {
        return evaluate(password) ? MAX_SCORE : 0;
    }

    @Override
    public String getFeedback() {
        return "Avoid repeating the same character 3 or more times in a row.";
    }

    @Override
    public String getRuleName() {
        return "No Repeated Characters";
    }
}