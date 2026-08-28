package com.appnamoro.appnamoro;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuarios")

public class UsuarioController {

    private List<Usuario> listaUsuario = new ArrayList <>();

    @PostMapping
    public Usuario salvarUsuario(@RequestBody Usuario novoUsuario){
        listaUsuario.add(novoUsuario);
        return novoUsuario;
    }

    @GetMapping
    public List<Usuario> mostrar(){
        return listaUsuario;
    }

}
