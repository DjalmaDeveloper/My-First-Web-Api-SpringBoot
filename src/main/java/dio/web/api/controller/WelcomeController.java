package dio.web.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController// Anotação para transformar esta classe em um componente controller. Esta classe é agora um RestController. Alguns de seus serviços serão serviços e recursos HTTP
public class WelcomeController {
    @GetMapping
    public String welcome(){ // O único metodo que a Classe possui, cuja função é exibir uma mensagem
        return "Welcome to My Spring Boot Web API";
    }
}
