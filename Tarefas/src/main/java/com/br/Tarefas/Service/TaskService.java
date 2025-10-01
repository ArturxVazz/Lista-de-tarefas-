package com.br.Tarefas.Service;

import com.br.Tarefas.Model.TaskDto;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class TaskService {
    private Map <String, TaskDto> mapTask;

    public TaskService(){
        mapTask = new LinkedHashMap<>();
    }

    public TaskDto adicionarTarefa(TaskDto novaTarefa) {
        mapTask.put(novaTarefa.getTitulo(), novaTarefa);
        return novaTarefa;
    }

    public List<TaskDto> ListarTodos (){
        return new ArrayList<>(mapTask.values());
    }

    public TaskDto AtualizarTarefas (String tituloOriginal,TaskDto tarefaAtualizada){
       if(mapTask.containsKey(tituloOriginal)) {
           mapTask.remove(tituloOriginal);
       }
       mapTask.put(tarefaAtualizada.getTitulo(), tarefaAtualizada);

       return tarefaAtualizada;
    }





}
