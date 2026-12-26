package rules;

import model.Password;

import  utility.CommonPasswordChecker;

public class CommonPasswordRule implements PasswordRule {

    private static final int MAX_SCORE = 5;
    private final CommonPasswordChecker checker;
    public CommonPasswordRule() {
        this(new CommonPasswordChecker());
    }
    public CommonPasswordRule(CommonPasswordChecker checker) {
        this.checker = checker;
    }

    @Override
    public boolean evaluate(Password password) {
        String value = password.getValue();
        return !value.isEmpty() && !checker.isCommon(value);
    }

    @Override
    public int getScore(Password password) {
        return evaluate(password) ? MAX_SCORE : 0;
    }

    @Override
    public String getFeedback() {
        return "Avoid common or easily guessed passwords.";
    }

    @Override
    public String getRuleName() {
        return "Not a Common Password";
    }
}
