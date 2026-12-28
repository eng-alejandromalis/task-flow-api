package controller;

import dto.TaskDTO.TaskRequestDTO;
import dto.TaskDTO.TaskResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.TaskService;

// Recebe o JSON, valida a entrada e responde com HTTP
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Cadastra nova tarefa
    @PostMapping("/save")
    public ResponseEntity<TaskResponseDTO> save(
            @RequestBody TaskRequestDTO dto
            ) {
        try {
            TaskResponseDTO response = taskService.save(dto);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Busca tarefa pelo id
    @GetMapping("/api/findById/{id}")
    public ResponseEntity<TaskResponseDTO> save(
            @PathVariable Long id
    ) {
        try {
            TaskResponseDTO response = taskService.findById(id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}