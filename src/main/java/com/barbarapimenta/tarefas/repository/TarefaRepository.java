package com.barbarapimenta.tarefas.repository;

import com.barbarapimenta.tarefas.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa,Long> {}
