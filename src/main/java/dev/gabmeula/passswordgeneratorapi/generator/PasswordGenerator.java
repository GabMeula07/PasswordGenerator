package dev.gabmeula.passswordgeneratorapi.generator;

import java.security.SecureRandom;

public class PasswordGenerator {
    
    String UPPERLETTERS = "ABCDFGHIJKLMNOPQRSTUVWXYZ";
    String LOWERLETTERS = "abcdfghijklmnopqrstuvwxyz";
    String NUMBERS = "0123456789";
    String SPECIALCHARTER = "@#!%";    

    PasswordGeneratorConfig config;
    SecureRandom random;

    String charPool;

    public PasswordGenerator(PasswordGeneratorConfig config){
       this.config = config;
       this.charPool = this.buildCharPool();
       this.random = new SecureRandom();
    }

    public String generate(){
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < config.lenght; i++){
           this.appendChar(sb);
        }

        return sb.toString();
    }

    private String buildCharPool(){

        StringBuilder charPool = new StringBuilder();
        
        if (config.includeLower) charPool.append(LOWERLETTERS);
        if (config.includeNumber) charPool.append(NUMBERS);
        if (config.includeUpper) charPool.append(UPPERLETTERS);
        if (config.includeSpecialChar) charPool.append(SPECIALCHARTER);

        return charPool.toString();

    }

    public StringBuilder appendChar(StringBuilder sb){
        
        int lc = random.nextInt(this.charPool.length());
        sb.append(this.charPool.charAt(lc));

        return sb;
    };

}
