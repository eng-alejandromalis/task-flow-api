package app.mapper;

import app.TaskDTO.TaskRequestDTO;
import app.TaskDTO.TaskResponseDTO;
import app.entity.TaskEntity;
import org.springframework.stereotype.Component;

import java.util.List;

// Converte TaskRequestDTO em TaskEntity e TaskEntity em TaskResponseDTO
@Component
public class TaskMapper {

    // Método que persiste os dados recebidos do controller
    public TaskEntity toEntity(TaskRequestDTO dto) {
        TaskEntity taskEntity = new TaskEntity();

        taskEntity.setTitle(dto.title());
        taskEntity.setDescription(dto.description());

        // Cria um novo objeto Entity e retorna com os dados do DTO
        return taskEntity;
    }

    // Método que converte os dados persistentes em resposta da API
    public TaskResponseDTO toDTO(TaskEntity taskEntity) {

        // Retorna um novo objeto DTO
        return new TaskResponseDTO(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getStatus()
        );
    }

    // Método que converte os dados persistentes em resposta da API
    public List<TaskResponseDTO> listToDTO(List<TaskEntity> list) {

        return list.stream()
                .map(task -> new TaskResponseDTO(
                        task.getId(),
                        task.getTitle(),
                        task.getDescription(),
                        task.getStatus()
                ))
                .toList();
    }
}
