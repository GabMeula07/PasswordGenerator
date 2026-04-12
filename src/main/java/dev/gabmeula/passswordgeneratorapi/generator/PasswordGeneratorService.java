package dev.gabmeula.passswordgeneratorapi.generator;

import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class PasswordGeneratorService {
    
    public Map<String, String> generatePassword(PasswordGeneratorConfig config){

        PasswordGenerator passwordGenerator = new PasswordGenerator(config);
        String password = passwordGenerator.generate();

        return Map.of("password", password);

    }


}
