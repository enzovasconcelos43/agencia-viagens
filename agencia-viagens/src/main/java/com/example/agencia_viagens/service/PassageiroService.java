package com.example.agencia_viagens.service;

import com.example.agencia_viagens.model.Passageiro;
import com.example.agencia_viagens.repository.PassageiroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PassageiroService {

    @Autowired 
    private PassageiroRepository repository;

    public List<Passageiro> listarTodos() {
        return repository.findAll();
    }

    public Optional<Passageiro> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Passageiro salvar(Passageiro passageiro) {
        return repository.save(passageiro);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }
}
