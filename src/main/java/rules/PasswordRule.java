package rules;

import model.Password;

public interface PasswordRule{

    boolean evaluate(Password password);

    int getScore(Password password);

    String getFeedback();

    String getRuleName();
}