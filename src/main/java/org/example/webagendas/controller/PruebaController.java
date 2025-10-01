package org.example.webagendas.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PruebaController {

    @GetMapping("/")
    public String home() {
        return "¡La base de datos está conectada y la app corre perfecto!";
    }
}
