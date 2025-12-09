package com.example.agencia_viagens.controller;

import com.example.agencia_viagens.model.Viagem;
import com.example.agencia_viagens.service.ViagemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/viagens")
public class ViagemController {

    @Autowired
    private ViagemService service;

    @GetMapping
    public List<Viagem> listar() {
        return service.listarTodos();
    }
    
    @GetMapping("/{id}")
    public Optional<Viagem> buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Viagem criar(@RequestBody Viagem viagem) {
        return service.salvar(viagem);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}
