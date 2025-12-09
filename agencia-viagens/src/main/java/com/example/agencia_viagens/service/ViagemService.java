package com.example.agencia_viagens.service;

import com.example.agencia_viagens.model.Viagem;
import com.example.agencia_viagens.repository.ViagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ViagemService {

    @Autowired
    private ViagemRepository repository;

    public List<Viagem> listarTodos() {
        return repository.findAll();
    }
    
    public Optional<Viagem> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Viagem salvar(Viagem viagem) {
        return repository.save(viagem);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}