package com.syscadastro.cadastro_dados.controller;


import com.syscadastro.cadastro_dados.infraestrutura.entitys.Dados;
import com.syscadastro.cadastro_dados.spaceBusiness.DadosService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/dados")
@RequiredArgsConstructor
public class DadosController {

    private final DadosService dadosService;

    @PostMapping
    public ResponseEntity<Void> salvarDados(@RequestBody  Dados dados){
        dadosService.salvarDados(dados);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Dados> buscarDadosPorEmail(@RequestParam String email ){
        return ResponseEntity.ok(dadosService.buscarDadosPorEmail(email));

    }

    @DeleteMapping
    public ResponseEntity<Void> deletarDadosPorEmail(@RequestParam String email){
        dadosService.deletarDadosPorEmail(email);
        return ResponseEntity.ok().build();
    }


    @PutMapping
    public ResponseEntity<Void> atualizarDadosPorId(@RequestParam Integer id,
        @RequestBody Dados dados){
        dadosService.atualizarDadosPorId(id,dados);
        return ResponseEntity.ok().build();
    }
}


