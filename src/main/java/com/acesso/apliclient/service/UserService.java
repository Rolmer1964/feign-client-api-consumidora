package com.acesso.apliclient.service;

import com.acesso.apliclient.client.UserClient;
import com.acesso.apliclient.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    UserClient userClient;

    public List<User> buscaListaUsuarios(){
        return userClient.buscaListaUsuarios();
    }


}
