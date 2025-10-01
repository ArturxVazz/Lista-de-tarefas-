package com.br.Tarefas.Controller;


import com.br.Tarefas.Model.TaskDto;
import com.br.Tarefas.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.config.Task;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/tarefas")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    private TaskService TaskService1;

    @GetMapping
    public List<TaskDto> ListarTodasAsTarefas(){
        return TaskService1.ListarTodos();
    }

    @PostMapping
    public TaskDto adicionarNovaTarefa(@RequestBody TaskDto novaTarefa){
        return TaskService1.adicionarTarefa(novaTarefa);
    }

    @PutMapping("/{tituloOriginal}")
    public TaskDto AtualizarTarefa(@PathVariable String tituloOriginal, @RequestBody TaskDto tarefaAtualizada){
        return TaskService1.AtualizarTarefas(tituloOriginal,tarefaAtualizada);
    }
}
