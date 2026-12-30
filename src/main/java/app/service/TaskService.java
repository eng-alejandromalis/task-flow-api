package app.service;

import app.TaskDTO.TaskRequestDTO;
import app.TaskDTO.TaskResponseDTO;
import app.mapper.TaskMapper;
import org.springframework.stereotype.Service;

import app.entity.TaskEntity;
import app.repository.TaskRepository;

import java.util.List;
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
    public Optional<TaskResponseDTO> findById (Long id) {
        Optional<TaskEntity> entity = this.taskRepository.findById(id);
        return entity.map(taskMapper::toDTO);
    }

    // Busca todas as tarefas
    public List<TaskResponseDTO> findAll () {
        List<TaskEntity> listEntity = this.taskRepository.findAll();
        return taskMapper.listToDTO(listEntity);
    }

    // Atualiza uma tarefa
    public TaskResponseDTO update (TaskRequestDTO dto, Long id) {
        TaskEntity entity = taskMapper.toEntity(dto);
        entity.setId(id);
        TaskEntity saved = this.taskRepository.save(entity);
        return taskMapper.toDTO(saved);
    }

    // Deleta uma tarefa
    public void delete (Long id) {
        this.taskRepository.deleteById(id);
    }
}
