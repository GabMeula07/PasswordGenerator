package dev.gabmeula.passswordgeneratorapi.generator;

import java.security.InvalidParameterException;

public class PasswordGeneratorConfig {
    
    public int lenght;
    public boolean includeUpper;
    public boolean includeLower;
    public boolean includeNumber;
    public boolean includeSpecialChar;

    public PasswordGeneratorConfig(
        int lenght,
        boolean includeNumber,
        boolean includeLower, 
        boolean includeSpecialChar, 
        boolean includeUpper
    ){
        
        this.setLenght(lenght);
        this.includeLower = includeLower;
        this.includeNumber = includeNumber;
        this.includeSpecialChar = includeSpecialChar;
        this.includeUpper = includeUpper;
    
    }

    public void setLenght(int newLength){

        if (newLength < 8){
            throw new InvalidParameterException("The Password Lenght is Minor than 8");
        }

        this.lenght = newLength;

    }

}
