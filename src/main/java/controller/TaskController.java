package controller;

import dto.TaskDTO.TaskRequestDTO;
import dto.TaskDTO.TaskResponseDTO;
import entity.TaskEntity;
import mapper.TaskMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import service.TaskService;

// Recebe o JSON, valida a entrada e responde com HTTP
@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapper taskMapper) {
        this.taskService = taskService;
        this.taskMapper = taskMapper;
    }

    // Cadastra nova tarefa
    @PostMapping
    public ResponseEntity<TaskResponseDTO> create(
            @RequestBody TaskRequestDTO dto
            ) {
        TaskEntity entity = taskMapper.toEntity(dto);
        TaskEntity saved = taskService.cadastrarTarefa(entity);
        TaskResponseDTO responseDTO = taskMapper.toResponseDTO(saved);

        return ResponseEntity.status(201).body(responseDTO);
    }
}
