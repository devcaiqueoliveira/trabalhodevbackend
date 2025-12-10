package com.devcaiqueoliveira.trabalhodevbackend.service;

import com.devcaiqueoliveira.trabalhodevbackend.entity.Tarefa;
import com.devcaiqueoliveira.trabalhodevbackend.repository.TarefaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class TarefaService {

    private final TarefaRepository repository;

    public List<Tarefa> listAll() {
        return repository.findAll();
    }

    public Optional<Tarefa> getById(Long id) {
        return repository.findById(id);
    }

    public Tarefa save(Tarefa tarefa) {
        return repository.save(tarefa);
    }

    public Tarefa update(Tarefa tarefa) {
        if (tarefa.getId() == null || !repository.existsById(tarefa.getId())) {
            throw new RuntimeException("Tarefa não encontrada para atualização");
        }
        return repository.save(tarefa);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
