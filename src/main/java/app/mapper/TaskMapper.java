package app.mapper;

import app.TaskDTO.TaskRequestDTO;
import app.TaskDTO.TaskResponseDTO;
import app.entity.TaskEntity;
import app.enums.TaskStatus;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

// Converte TaskRequestDTO em TaskEntity e TaskEntity em TaskResponseDTO
@Component
public class TaskMapper {

    // Método que persiste os dados recebidos do controller
    public TaskEntity toEntity(TaskRequestDTO dto) {
        TaskEntity entity = new TaskEntity();

        entity.setTitle(dto.title());
        entity.setDescription(dto.description());
        entity.setStatus(TaskStatus.PENDING);

        // Cria um novo objeto Entity e retorna com os dados do DTO
        return entity;
    }

    // Método que atualiza os dados da entity recebidos do request
    public TaskEntity updateEntity(TaskRequestDTO dto, TaskEntity entity) {
        entity.setTitle(dto.title());
        entity.setDescription(dto.description());

        return entity;
    }

    // Método que converte os dados persistentes em resposta da API
    public TaskResponseDTO toDTO(TaskEntity entity) {

        // Retorna um novo objeto DTO
        return new TaskResponseDTO(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getStatus()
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
