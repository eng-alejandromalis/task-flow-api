package mapper;

import dto.TaskDTO.TaskRequestDTO;
import dto.TaskDTO.TaskResponseDTO;
import entity.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    // Método que persiste os dados recebidos do controller
    public TaskEntity toEntity(TaskRequestDTO dto) {
        TaskEntity taskEntity = new TaskEntity();

        taskEntity.setTitle(dto.title());
        taskEntity.setDescription(dto.description());

        return taskEntity;
    }

    // Método que converte os dados persistentes em resposta da API
    public TaskResponseDTO taskResponseDTO(TaskEntity taskEntity) {
        return new TaskResponseDTO(
                taskEntity.getId(),
                taskEntity.getTitle(),
                taskEntity.getDescription(),
                taskEntity.getStatus()
        );
    }
}
