package com.acesso.apliclient.controller;


import com.acesso.apliclient.model.User;
import com.acesso.apliclient.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {


    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> retornaListaUsuarios() {
        List<User> retorno = userService.buscaListaUsuarios();
        return ResponseEntity.ok(retorno);
    }

}
