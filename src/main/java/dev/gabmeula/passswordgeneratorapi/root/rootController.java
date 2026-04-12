package dev.gabmeula.passswordgeneratorapi.root;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/")
public class rootController {
    

    @GetMapping()
    public ResponseEntity<Map<String, String>> root(){

        return ResponseEntity.ok(Map.of("msg", "Bem vindo a Minha Nova Senha"));

    }

}
