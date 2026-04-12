package dev.gabmeula.passswordgeneratorapi.generator;

import java.security.InvalidParameterException;
import java.security.SecureRandom;

public class PasswordGenerator {
    
    String UPPERLETTERS = "ABCDFGHIJKLMNOPQRSTUVWXYZ";
    String LOWERLETTERS = "abcdfghijklmnopqrstuvwxyz";
    String NUMBERS = "0123456789";
    String SYMBOLS = "@#!%";    

    PasswordGeneratorConfig config;
    SecureRandom random;

    String charPool;

    StringBuilder password; 

    public PasswordGenerator(PasswordGeneratorConfig config){

        if (config.lenght() < 8){
            throw new InvalidParameterException("Password must be at least 8 characters long");
        }
    
       this.config = config;
       this.charPool = this.buildCharPool();
       this.random = new SecureRandom();
       this.password = initPassword();
    }

    public String generate(){

        while(password.length() < config.lenght()){
            password.append(this.appendChar());
        }

        char[] chars = password.toString().toCharArray();
        shuffle(chars);                                                                                                                                  
        return new String(chars); 
        
    }

    private void shuffle(char[] chars) {                                                                                                                 
      for (int i = chars.length - 1; i > 0; i--) {                                                                                                     
          int j = random.nextInt(i + 1);                                                                                                               
          char tmp = chars[i];                
          chars[i] = chars[j];                                                                                                                         
          chars[j] = tmp;
      }                                                                                                                                                
     } 

    private String buildCharPool(){

        System.out.println(config.toString());

        StringBuilder charPool = new StringBuilder();
        
        if (config.includeLower()) charPool.append(LOWERLETTERS);
        if (config.includeNumber()) charPool.append(NUMBERS);
        if (config.includeUpper()) charPool.append(UPPERLETTERS);
        if (config.includeSymbols()) charPool.append(SYMBOLS);

        return charPool.toString();

    }

    public char appendChar(){
        
        int lc = random.nextInt(this.charPool.length());
        char c = this.charPool.charAt(lc);

        return c;
    };

    public StringBuilder initPassword(){
        StringBuilder sb = new StringBuilder();

        if (config.includeLower()){
          int i = random.nextInt(LOWERLETTERS.length());
          sb.append(LOWERLETTERS.charAt(i));  
        } 
        if (config.includeNumber()) {
            int i = random.nextInt(NUMBERS.length());
            sb.append(NUMBERS.charAt(i));  
        }
        if (config.includeUpper()){
            int i = random.nextInt(UPPERLETTERS.length());
            sb.append(UPPERLETTERS.charAt(i));  
        }
        if (config.includeSymbols()) {
            int i = random.nextInt(SYMBOLS.length());
            sb.append(SYMBOLS.charAt(i));  
        };

        return sb;

    }

}
