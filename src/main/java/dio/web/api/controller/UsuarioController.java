package dio.web.api.controller;

import dio.web.api.model.Usuario;
import dio.web.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UsuarioController {
    @Autowired // Para necessidade da implementação
    UsuarioRepository repository;
    @GetMapping()
    public List<Usuario> getUsers(){
        return repository.findAll();
    }
    @GetMapping("/{username}")
    public Usuario getOne(@PathVariable("username") String username){
        return repository.findByUsername(username);
    }
    @DeleteMapping("/{id}") // Nesse caso, use o Postman para testar a função 'DELETE'
    public void deleteUser(@PathVariable("id") Integer id){
        repository.deleteById(id);
    }
    @PostMapping() // Nesse caso, use o Postman para testar a função 'POST': POST -> Body -> raw -> JSON
    public void postUser(@RequestBody Usuario usuario){
        repository.save(usuario);
    }
    @PutMapping() // Nesse caso, use o Postman para testar a função 'PUT'
    public void putUser(@RequestBody Usuario usuario){
        repository.save(usuario);
    }
}
