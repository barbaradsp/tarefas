package com.barbarapimenta.tarefas.controller;

import com.barbarapimenta.tarefas.model.Tarefa;
import com.barbarapimenta.tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaRepository tarefaRepository;

    @PostMapping
    public void criatTarefa(@RequestBody Tarefa tarefa){
        tarefaRepository.save(tarefa);
    }

    @GetMapping
    public List<Tarefa> listarTarefas(){
        return tarefaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Tarefa> listarTarefa(@PathVariable Long id){
        return tarefaRepository.findById(id);
    }

    @PutMapping("/{id}")
    public void atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefa){
        tarefa.setId(id);
        tarefaRepository.save(tarefa);
    }

    @DeleteMapping("/{id}")
    public void removerTarefa(@PathVariable Long id){
        tarefaRepository.deleteById(id);
    }
}
