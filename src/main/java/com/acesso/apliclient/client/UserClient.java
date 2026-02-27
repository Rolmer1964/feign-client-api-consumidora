package com.acesso.apliclient.client;


import com.acesso.apliclient.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;


// O nome pode ser qualquer identificador, e url pode ser configurada via application.yaml
@FeignClient(name = "userClient", url = "${user.api.url}")
public interface UserClient {

    @GetMapping("/api/users")
    List<User> buscaListaUsuarios();
}

