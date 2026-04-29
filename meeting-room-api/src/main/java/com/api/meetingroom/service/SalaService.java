package com.api.meetingroom.service;

import com.api.meetingroom.model.Sala;
import com.api.meetingroom.repository.SalaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SalaService {

    private final SalaRepository repository;

    public SalaService(SalaRepository repository) {
        this.repository = repository;
    }

    public List<Sala> listar() {
        return repository.findAll();
    }

    public Sala buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sala não encontrada com id: " + id));
    }

    public Sala salvar(Sala sala) {
        if (sala.getNome() == null || sala.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome da sala é obrigatório.");
        }
        if (sala.getCapacidade() == null || sala.getCapacidade() <= 0) {
            throw new IllegalArgumentException("Capacidade deve ser maior que zero.");
        }
        if (sala.getLocalizacao() == null || sala.getLocalizacao().isBlank()) {
            throw new IllegalArgumentException("Localização da sala é obrigatória.");
        }
        return repository.save(sala);
    }

    public Sala atualizar(Long id, Sala dados) {
        Sala sala = buscarPorId(id);
        sala.setNome(dados.getNome());
        sala.setCapacidade(dados.getCapacidade());
        sala.setLocalizacao(dados.getLocalizacao());
        return repository.save(sala);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }
}
