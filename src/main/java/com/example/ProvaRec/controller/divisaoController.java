package com.example.ProvaRec.controller;

import com.example.ProvaRec.dtos.divisaoDtos;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/prova")
@CrossOrigin
public class divisaoController {

    @GetMapping("/realizarCalculo")
    public ResponseEntity<divisaoDtos> realizarCalculo(@RequestParam double numero) {

        double divisor = 3;
        double resultadoCalculo = numero / divisor;

        divisaoDtos response = new divisaoDtos(divisor, resultadoCalculo);

        return ResponseEntity.ok(response);
    }
}