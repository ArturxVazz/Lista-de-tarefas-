package com.br.Tarefas.Service;

import com.br.Tarefas.Model.TaskDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TaskService {
    private Map <String, TaskDto> mapTask;

    public TaskService(){
        mapTask = new HashMap<>();
    }

    public TaskDto adicionarTarefa(TaskDto novaTarefa) {
        mapTask.put(novaTarefa.getTitulo(), novaTarefa);
        return novaTarefa;
    }


    public List<TaskDto> ListarTodos (){
        return new ArrayList<>(mapTask.values());
    }

}
