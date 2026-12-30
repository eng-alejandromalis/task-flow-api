package app.controller;

import app.TaskDTO.TaskRequestDTO;
import app.TaskDTO.TaskResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import app.service.TaskService;

import java.util.List;
import java.util.Optional;

// Recebe o JSON, valida a entrada e responde com HTTP
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // Cadastra nova tarefa
    @PostMapping("/api/save")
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
    public ResponseEntity<TaskResponseDTO> findById(
            @PathVariable Long id
    ) {
        try {
            Optional<TaskResponseDTO> response = taskService.findById(id);
            return response.map(taskResponseDTO -> new ResponseEntity<>(taskResponseDTO, HttpStatus.OK))
                    .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND)
                    );
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Busca todas as tarefas
    @GetMapping("/api/findAll")
    public ResponseEntity<List<TaskResponseDTO>> findAll() {
        try {
            List<TaskResponseDTO> response = taskService.findAll();
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Atualiza uma tarefa
    @PutMapping("/api/update")
    public ResponseEntity<TaskResponseDTO> update(
            @RequestBody TaskRequestDTO dto,
            @PathVariable Long id
    ) {
        try {
            TaskResponseDTO response = this.taskService.update(dto, id);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    // Deleta uma tarefa
    @DeleteMapping("/api/delete")
    public ResponseEntity<TaskResponseDTO> delete(
            @PathVariable Long id
    ) {
        try {
            taskService.delete(id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
}