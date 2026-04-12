package dev.gabmeula.passswordgeneratorapi.generator;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/password")
public class PasswordGeneratorController {

    private final PasswordGeneratorService passwordGeneratorService;

    public PasswordGeneratorController(PasswordGeneratorService passwordGeneratorService){
        this.passwordGeneratorService = passwordGeneratorService;
    }

    @PostMapping("/")
    public ResponseEntity<Map<String, String>> generatePassword(@Valid @RequestBody PasswordGeneratorConfig config){

        Map<String,String> response = passwordGeneratorService.generatePassword(config);
    
        return ResponseEntity.ok(response);

        
    }
}
