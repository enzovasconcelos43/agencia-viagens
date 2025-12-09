package com.example.agencia_viagens.controller;

import com.example.agencia_viagens.model.Destino;
import com.example.agencia_viagens.service.DestinoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/destinos")
public class DestinoController {

    @Autowired
    private DestinoService service;

    @GetMapping
    public List<Destino> listar() {
        return service.listarTodos();
    }
    
    @GetMapping("/{id}")
    public Optional<Destino> buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public Destino criar(@RequestBody Destino destino) {
        return service.salvar(destino);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}