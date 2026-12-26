package rules;
import model.Password;
public class UppercaseRule implements PasswordRule {

private static final  int MAX_SCORE = 15;

    @Override
    public boolean evaluate(Password password) {
        for (char c : password.getValue().toCharArray()){

            if (Character.isUpperCase(c)){
                return  true;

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
        return "Include at least one upper case letter (A-Z)";
    }


    @Override
    public String getRuleName() {
        return "Uppercase Letter";
    }
}
