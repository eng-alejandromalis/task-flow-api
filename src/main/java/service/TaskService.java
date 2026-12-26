package service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import domain.TaskModel;
import repository.TaskRepository;

@Service
public class TaskService {
    
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Cadastra uma nova tarefa
    public void cadastrarTarefa (TaskModel taskModel) {
        taskRepository.save(taskModel);
    }

    // Busca todas as tarefas cadastradas
    public List<TaskModel> buscarTarefas() {
        return taskRepository.findAll();
    }

    // Busca uma tarefa pelo ID
    public Optional<TaskModel> buscarTarefaPorId(Long id) {
        return taskRepository.findById(id);
    }

    // Atualiza uma tarefa existente
    public void atualizarTarefa(TaskModel taskModel) {
        taskRepository.save(taskModel);
    }

    // Deleta uma tarefa pelo ID
    public void deletarTarefa(Long id) {
        taskRepository.deleteById(id);  
    }
}
