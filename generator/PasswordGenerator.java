package generator;

import java.security.InvalidParameterException;
import java.security.SecureRandom;;

public class PasswordGenerator {
    
    String UPPERLETTERS = "ABCDFGHIJKLMNOPQRSTUVWXYZ";
    String LOWERLETTERS = "abcdfghijklmnopqrstuvwxyz";
    String NUMBERS = "0123456789";
    String SPECIALCHARTER = "@#!%";    

    int lenght;
    boolean includeUpper;
    boolean includeLower;
    boolean includeSpecialChar;
    boolean includeNumber;
    SecureRandom random;

    public PasswordGenerator(PasswordGeneratorConfig config){
       setLenght(config.lenght);

       this.includeLower = config.includeLower;
       this.includeUpper = config.includeUpper;
       this.includeSpecialChar = config.includeSpecialChar;
       this.includeNumber = config.includeNumber;

       this.random = new SecureRandom();
    }

    public void setLenght(int newLength ){
        if (newLength <= 8){
            throw new InvalidParameterException("The password lenght is invalid");
        }
        this.lenght = newLength;
        
    }

    public String generate(){
        StringBuffer sb = new StringBuffer();

        for (int i = 0; i < lenght; i++){

            sb = this.appendUpperChar(sb);
            sb = this.appendLowerChar(sb);
            sb = this.appendSpecialChar(sb);
            sb = this.appendNumberChar(sb);

        }

        return sb.toString();
    }

    public StringBuffer appendLowerChar(StringBuffer sb){
        if (!this.includeLower){
            return sb;
        }

        int lc = random.nextInt(LOWERLETTERS.length());
        sb.append(LOWERLETTERS.charAt(lc));

        return sb;
    };

    public StringBuffer appendNumberChar(StringBuffer sb){
        if (!this.includeNumber){
            return sb;
        }

        int n = random.nextInt(NUMBERS.length());
        sb.append(NUMBERS.charAt(n));

        return sb;
    };

    public StringBuffer appendSpecialChar(StringBuffer sb){
        if (!this.includeSpecialChar){
            return sb;
        }

        int sc = random.nextInt(SPECIALCHARTER.length());
        sb.append(SPECIALCHARTER.charAt(sc));

        return sb;
    };

    public StringBuffer appendUpperChar(StringBuffer sb){
        if (!this.includeUpper){
            return sb;
        }

        int uc = random.nextInt(UPPERLETTERS.length());
        sb.append(UPPERLETTERS.charAt(uc));

        return sb;
    };

}
