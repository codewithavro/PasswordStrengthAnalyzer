package model;

public class Password {

    private final String value;

    public Password(String value){
        if (value == null) {
            throw new IllegalArgumentException("Password cannot be null.");
        }
        this.value = value;

    }

    public String getValue() {
        return value;
    }


    public int getLength(){

        return value.length();
    }

}
