
package com.example.agencia_viagens.controller;

import com.example.agencia_viagens.model.Passageiro;
import com.example.agencia_viagens.service.PassageiroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/passageiros")
public class PassageiroController {

    @Autowired
    private PassageiroService service;

    @GetMapping
    public List<Passageiro> listar() {
        return service.listarTodos();
    }
    
    @GetMapping("/{id}")
    public Optional<Passageiro> buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Passageiro criar(@RequestBody Passageiro passageiro) {
        return service.salvar(passageiro);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}