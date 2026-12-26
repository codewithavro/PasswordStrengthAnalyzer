package analyzer;

public class StrengthCalculator {

public String calculateLabel(int score){

    if(score >= 90){

        return  "Very Strong";

    } else if(score >= 70){

        return "Strong";
    } else if (score >= 50){

        return  "Good";
    } else if (score >= 30) {

        return "Fair";
    }

    return "Weak";
}


}
