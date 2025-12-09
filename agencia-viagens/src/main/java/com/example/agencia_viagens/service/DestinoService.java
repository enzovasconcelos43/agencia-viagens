package com.example.agencia_viagens.service;

import com.example.agencia_viagens.model.Destino;
import com.example.agencia_viagens.repository.DestinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DestinoService {

    @Autowired
    private DestinoRepository repository;

    public List<Destino> listarTodos() {
        return repository.findAll();
    }

    public Optional<Destino> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Destino salvar(Destino destino) {
        return repository.save(destino);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}