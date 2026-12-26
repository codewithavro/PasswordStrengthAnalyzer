package rules;

import model.Password;

public class DigitRule implements  PasswordRule {


private static  final int MAX_SCORE = 15;

    @Override
    public boolean evaluate(Password password) {
        for (char c : password.getValue().toCharArray()){
            if(Character.isDigit(c)){
                return true;
            }
        }

        return false;
    }

    @Override
    public int getScore(Password password) {
        return  evaluate(password) ? MAX_SCORE : 0;
    }


    @Override
    public String getFeedback() {
        return "Include at least one number (0-9)";
    }

    @Override
    public String getRuleName() {
        return "Numeric Digits";
    }
}