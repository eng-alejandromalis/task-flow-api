package service;

import java.util.List;
import java.util.Optional;

import dto.TaskDTO.TaskRequestDTO;
import dto.TaskDTO.TaskResponseDTO;
import mapper.TaskMapper;
import org.springframework.stereotype.Service;

import entity.TaskEntity;
import repository.TaskRepository;

// Coordena a criação da tarefa e suas regras de negócio
@Service
public class TaskService {
    
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public TaskService(TaskRepository taskRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    // Cadastra uma nova tarefa
    public TaskResponseDTO cadastrarTarefa (TaskRequestDTO dto){

        TaskEntity entity = taskMapper.toEntity(dto);
        TaskEntity saved = taskRepository.save(entity);
        return taskMapper.toDTO(saved);
    }

    // Busca todas as tarefas cadastradas
    public List<TaskEntity> buscarTarefas() {
        return taskRepository.findAll();
    }

    // Busca uma tarefa pelo ID
    public Optional<TaskEntity> buscarTarefaPorId(Long id) {
        return taskRepository.findById(id);
    }

    // Atualiza uma tarefa existente
    public void atualizarTarefa(TaskEntity taskEntity) {
        taskRepository.save(taskEntity);
    }

    // Deleta uma tarefa pelo ID
    public void deletarTarefa(Long id) {
        taskRepository.deleteById(id);  
    }
}
