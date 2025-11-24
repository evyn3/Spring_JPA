package com.profwild.aulaSpring.resources;

import com.profwild.aulaSpring.entities.User;
import com.profwild.aulaSpring.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController //controlar as consultas do tipo rest
@RequestMapping(value = "/users")
@CrossOrigin(origins = "*")

//tá relacionado com a parte web
//controller
//controla as requisições rest
public class UserResource {
    @Autowired //identifica que uma classe tem dependência direta de outra
    private UserService service;

    @GetMapping //
    public ResponseEntity<List<User>> findAll() { //metodo findAll
        List<User> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id){
        User obj = service.findById(id);
        return ResponseEntity.ok().body(obj);
    }
}
