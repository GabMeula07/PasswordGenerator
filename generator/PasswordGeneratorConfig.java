package generator;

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
        
        this.lenght = lenght;
        this.includeLower = includeLower;
        this.includeNumber = includeNumber;
        this.includeSpecialChar = includeSpecialChar;
        this.includeUpper = includeUpper;
    
    }

}
