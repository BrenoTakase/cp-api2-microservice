package br.com.fiap.cpmicroservice2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/animais")
public class FazendaController {
    
    @GetMapping("/")
    public String animais(){
        return "Temos cavalo, porco, ovelha...";
    }

    @GetMapping("/quantidade")
    public String quantidade(){
        return "Temos 10 animais";
    }

}
