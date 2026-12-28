package service;

import dto.TaskDTO.TaskRequestDTO;
import dto.TaskDTO.TaskResponseDTO;
import mapper.TaskMapper;
import org.springframework.stereotype.Service;

import entity.TaskEntity;
import repository.TaskRepository;

import java.util.Optional;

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
    public TaskResponseDTO save (TaskRequestDTO dto){
        TaskEntity entity = taskMapper.toEntity(dto);
        TaskEntity saved = taskRepository.save(entity);
        return taskMapper.toDTO(saved);
    }

    // Busca a tarefe pelo id
    public TaskResponseDTO findById (Long id) {
        Optional<TaskEntity> entity = this.taskRepository.findById(id);
        return taskMapper.toDTO(entity.get());
    }
}
